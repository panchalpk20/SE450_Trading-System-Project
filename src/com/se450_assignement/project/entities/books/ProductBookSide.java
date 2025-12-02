package com.se450_assignement.project.entities.books;

import com.se450_assignement.project.managers.UserManager;
import com.se450_assignement.project.dtos.TradableDTO;
import com.se450_assignement.project.entities.core.BookSide;
import com.se450_assignement.project.entities.core.interfaces.Tradable;
import com.se450_assignement.project.entities.core.pricing.Price;
import com.se450_assignement.project.entities.tradables.QuoteSide;
import com.se450_assignement.project.exceptions.DataValidationException;
import com.se450_assignement.project.exceptions.InvalidPriceException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class ProductBookSide {

    private final TreeMap<Price, ArrayList<Tradable>> bookEntries;
    private BookSide side;

    public ProductBookSide(BookSide bookSide) throws DataValidationException {
        setSide(bookSide);

        if (side == BookSide.BUY)
            bookEntries = new TreeMap<>(Comparator.reverseOrder());
        else
            bookEntries = new TreeMap<>();
    }

    private void setSide(BookSide bookSide) throws DataValidationException {
        if (bookSide == null) {
            throw new DataValidationException("Bookside cannot be null");
        }
        this.side = bookSide;
    }

    // tradable DTo
    public TradableDTO add(Tradable o) throws DataValidationException {
        Price p = o.getPrice();
        if (!bookEntries.containsKey(p)) {
            bookEntries.put(p, new ArrayList<>());
        }

        bookEntries.get(p).add(o);

        TradableDTO tradableDTO = o.makeTradableDTO();

        //updating user
        UserManager.getInstance().updateTradable(o.getUser(), tradableDTO);


        return tradableDTO;
    }

    public Price topOfBookPrice() {
        if (bookEntries.isEmpty()) return null;
        return bookEntries.firstKey();
    }

    public int topOfBookVolume() {
        if (bookEntries.isEmpty( )) return 0;

        int totalVol = 0;
        for (Tradable t : bookEntries.firstEntry().getValue()) {
            totalVol += t.getRemainingVolume();
        }
        return totalVol;
    }

    public TradableDTO removeQuotesForUser(String userName) throws DataValidationException {
        for (Map.Entry<Price, ArrayList<Tradable>> entry : bookEntries.entrySet()) {
            for (Tradable t : entry.getValue()) {
                if (t.getUser().equals(userName) && t instanceof QuoteSide) {
                    // updated user in cancel method below
                    return cancel(t.getId());
                }
            }
        }
        return null;
    }

    public TradableDTO cancel(String tradableId) throws DataValidationException {
        for (Map.Entry<Price, ArrayList<Tradable>> entry : bookEntries.entrySet()) {
            ArrayList<Tradable> tradableList = entry.getValue();
            for (int i = 0; i < tradableList.size(); i++) {
                Tradable t = tradableList.get(i);
                if (t.getId().equals(tradableId)) {
                    System.out.println("**CANCEL: " + t);
                    t.setCancelledVolume(t.getCancelledVolume() + t.getRemainingVolume());
                    t.setRemainingVolume(0);
                    tradableList.remove(i);
                    // decrease index since we removed
                    i--;
                    if (tradableList.isEmpty()) {
                        bookEntries.remove(entry.getKey());
                    }
                    //updating user data
                    UserManager.getInstance().updateTradable(t.getUser(), new TradableDTO(t));


                    return t.makeTradableDTO();
                }
            }
        }
        return null;
    }

    public void tradeOut(Price price, int volToTrade) throws InvalidPriceException, DataValidationException {
        // Get the top of book Price
        Price topPrice = topOfBookPrice();

        // Check if the price is null
        if (topPrice == null) {
            return;
        }

        // Top price is > the price passed in?
        if (topPrice.greaterThan(price)) {
            return;
        }

        //Get the ArrayList of Tradables at the top of book price (atPrice?) 
        ArrayList<Tradable> atPrice = bookEntries.get(topPrice);

        // Sum the volume of all tradables at the top of book price.
        int totalVolAtPrice = 0;

        for (Tradable t : atPrice) {
            totalVolAtPrice += t.getRemainingVolume();
        }

        if (volToTrade >= totalVolAtPrice) {
            // for each tradable t in atPrice
            for (Tradable t : atPrice) {
                //save int remainingVolume of tradable t as rv
                int rv = t.getRemainingVolume();
                // set filledVolume of t to be t's originalVolume
                t.setFilledVolume(t.getOriginalVolume());
                // set remainingVolume of t to be 0
                t.setRemainingVolume(0);
                // Print FULL FILL message
                System.out.println("\tFULL FILL: (" + t.getSide() + " " + t.getFilledVolume() + ")" + " " + t);
                // remove bookEntries arraylist for top of book price

                UserManager.getInstance().updateTradable(t.getUser(), new TradableDTO(t));
            }
            bookEntries.remove(topPrice);
        } else {
            // set int reminder to volToTrade
            int reminder = volToTrade;

            // for each tradable t in atPrice
            for (Tradable t : atPrice) {
                // set double ratio to remining volume of t / total volume at price
                double ratio = (double) t.getRemainingVolume() / (double) totalVolAtPrice;

                // allocating percentage of the volume
                //set int toTrade as ceiling of volToTrade * ratio
                int toTrade = (int) Math.ceil(volToTrade * ratio);

                // reset toTrade to min of current toTrade and reminder
                toTrade = Math.min(toTrade, reminder);

                // set Tradable t's filledVolume to current filledVolume + toTrade
                t.setFilledVolume(t.getFilledVolume() + toTrade);

                //set Tradable T's remining volume to its current remining volume - toTrade
                t.setRemainingVolume(t.getRemainingVolume() - toTrade);

                // print PARTIAL FILL message
                System.out.println("\tPARTIAL FILL: (" + t.getSide() + " " + t.getFilledVolume() + ") " + t);

                // subtract toTrade from reminder
                reminder = reminder - toTrade;

                UserManager.getInstance().updateTradable(t.getUser(), new TradableDTO(t));
            }
        }


    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Side: ").append(side).append("\n");
        if (bookEntries.isEmpty()) {
            sb.append("\t");
            sb.append("<Empty>\n");
            return sb.toString();
        }

        for (Map.Entry<Price, ArrayList<Tradable>> entry : bookEntries.entrySet()) {
            sb.append("\t").append(entry.getKey()).append(":\n");
            for (Tradable t : entry.getValue()) {
                sb.append("\t\t").append(t).append("\n");
            }
        }
        sb.append("\n");
        return sb.toString();
    }

}
