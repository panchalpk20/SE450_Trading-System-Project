package com.se450_assignement.project.entities.books;

import com.se450_assignement.project.dtos.TradableDTO;
import com.se450_assignement.project.entities.core.BookSide;
import com.se450_assignement.project.entities.core.interfaces.Tradable;
import com.se450_assignement.project.entities.core.pricing.Price;
import com.se450_assignement.project.entities.tracker.CurrentMarketTracker;
import com.se450_assignement.project.entities.tradables.Quote;
import com.se450_assignement.project.exceptions.DataValidationException;
import com.se450_assignement.project.exceptions.DataValidationException;
import com.se450_assignement.project.exceptions.InvalidPriceException;

public class ProductBook {

    private String product;
    private ProductBookSide buySide;
    private ProductBookSide sellSide;

    public ProductBook(String productSymbol) throws DataValidationException {
        setProduct(productSymbol);
        setBuySide(new ProductBookSide(BookSide.BUY));
        setSellSide(new ProductBookSide(BookSide.SELL));
    }

    private void setProduct(String product) throws DataValidationException {
        if (product == null || product.isEmpty()) {
            throw new DataValidationException("Product cannot be null or empty");
        }
        if (!product.matches("[A-Z0-9.]{1,5}")) {
            throw new DataValidationException("Invalid product code. Must be 1–5 characters (letters, digits, or dot).");
        }
        this.product = product;
    }

    private void setBuySide(ProductBookSide buySide) throws DataValidationException {
        if(buySide == null){
            throw new DataValidationException("buy side cannot be null");
        }

        this.buySide = buySide;
    }

    private void setSellSide(ProductBookSide sellSide) throws DataValidationException {
        if(buySide == null){
            throw new DataValidationException("sell side cannot be null");
        }
        this.sellSide = sellSide;
    }

    public TradableDTO cancel(BookSide side, String orderId) throws DataValidationException, InvalidPriceException {
        if (side == null || orderId == null) {
            throw new DataValidationException("null side or orderid");
        }
        if (side == BookSide.BUY) {
            TradableDTO cancelled = buySide.cancel(orderId);
            //updating market
            updateMarket();
            return cancelled;
        } else if (side == BookSide.SELL) {
            TradableDTO cancelled = sellSide.cancel(orderId);
            //updating market
            updateMarket();
            return cancelled;
        } else {
            throw new DataValidationException("Invalid BookSide.");
        }
    }


    public TradableDTO[] add(Quote quote) throws DataValidationException, InvalidPriceException {

        if (quote == null) {
            throw new DataValidationException("Quote cannot be null.");
        }

        removeQuotesForUser(quote.getUser());

        TradableDTO buyDto = add(quote.getQuoteSide(BookSide.BUY));
        TradableDTO sellDto = add(quote.getQuoteSide(BookSide.SELL));

        tryTrade();

        return new TradableDTO[]{buyDto, sellDto};
    }


    public TradableDTO add(Tradable tradable) throws DataValidationException, InvalidPriceException {
        if (tradable == null) {
            throw new DataValidationException("Tradable cannot be null.");
        }

         //System.out.println("**ADD: " + tradable);

        TradableDTO dto;
        if (tradable.getSide() == BookSide.BUY) {
            dto = buySide.add(tradable);
        } else {
            dto = sellSide.add(tradable);
        }

        tryTrade();
        updateMarket();

        return dto;
    }


    public TradableDTO[] removeQuotesForUser(String userName) throws DataValidationException, InvalidPriceException {
        if (userName == null || userName.trim().isEmpty()) {
            throw new DataValidationException("Username is null or empty");
        }
        TradableDTO buyDto = buySide.removeQuotesForUser(userName);
        TradableDTO sellDto = sellSide.removeQuotesForUser(userName);
        updateMarket();
        return new TradableDTO[]{buyDto, sellDto};
    }


    public void  tryTrade() throws InvalidPriceException, DataValidationException {

        // Get the top BUY price
        Price topBuyPrice = buySide.topOfBookPrice();
        // Get the top SELL price
        Price topSellPrice = sellSide.topOfBookPrice();

        // Check if either top price is null;
        if (topBuyPrice == null || topSellPrice == null) {
            return;
        }

        // Check if the top SELL price is greater than the top BUY price
//        if (topSellPrice.greaterThan(topBuyPrice)) {
//            return;
//        }

        int buyVolume = buySide.topOfBookVolume();
        int sellVolume = sellSide.topOfBookVolume();

        int totalToTrade = Math.max(buyVolume, sellVolume);

        // Check if the totalToTrade amount is greater than 0
        while (totalToTrade > 0) {
            // get top buy price and top sell price
            topBuyPrice = buySide.topOfBookPrice();
            topSellPrice = sellSide.topOfBookPrice();

            if (topBuyPrice == null || topSellPrice == null) {
                return;
            }

            // if top sell is greater than top buy then return
            if (topSellPrice.greaterThan(topBuyPrice)) {
                return;
            }

            // calculate the toTrade amount as the min of the BUY & SELL top of book volumes.
            int toTrade = Math.min(buySide.topOfBookVolume(), sellSide.topOfBookVolume());

            // top buy/sell and totradeVolume
            buySide.tradeOut(topBuyPrice, toTrade);
            sellSide.tradeOut(topBuyPrice, toTrade);

            totalToTrade = totalToTrade - toTrade;

        }

    }

    public String getTopOfBookString(BookSide side) throws DataValidationException {
        Price topPrice;
        int vol;

        if (side == BookSide.BUY) {
            topPrice = buySide.topOfBookPrice();
            vol = buySide.topOfBookVolume();
        } else if (side == BookSide.SELL) {
            topPrice = sellSide.topOfBookPrice();
            vol = sellSide.topOfBookVolume();
        } else {
            throw new DataValidationException("Invalid BookSide.");
        }

        if (topPrice == null) {
            return "Top of " + side + " book: $0.00 x 0";
        }

        return "Top of " + side + " book: " + topPrice + " x " + vol;
    }


    // report current market
    private void updateMarket() throws DataValidationException, InvalidPriceException {
        Price topBuy = buySide.topOfBookPrice();
        Price topSell = sellSide.topOfBookPrice();


        CurrentMarketTracker.getInstance().updateMarket(product, topBuy, buySide.topOfBookVolume(), topSell, sellSide.topOfBookVolume());
    }



    @Override
    public String toString() {
        String s = "--------------------------------------------\n" +
                "Product Book: " + product + "\n" + buySide.toString() + "" + sellSide.toString()
                +"--------------------------------------------";
        return s;
    }


}
