package com.se450_assignement.project.entities.tracker;

import com.se450_assignement.project.entities.core.pricing.Price;
import com.se450_assignement.project.exceptions.InvalidPriceException;

public class CurrentMarketTracker {

    private static volatile CurrentMarketTracker instance;

    private CurrentMarketTracker() {
    }

    public static CurrentMarketTracker getInstance() {
        if (instance == null) {
            synchronized (CurrentMarketTracker.class) {
                if (instance == null) {
                    instance = new CurrentMarketTracker();
                }
            }
        }
        return instance;
    }

    public void updateMarket(String symbol, Price buyPrice, int buyVolume, Price sellPrice, int sellVolume) throws InvalidPriceException {
        // Calculate market width
        Price marketWidth;
        if (buyPrice != null && sellPrice != null) {
            marketWidth = sellPrice.subtract(buyPrice);
        } else {
            marketWidth = new Price(0);
        }

        // Create CurrentMarketSide objects for buy and sell sides
        CurrentMarketSide buySide = new CurrentMarketSide(buyPrice, buyVolume);
        CurrentMarketSide sellSide = new CurrentMarketSide(sellPrice, sellVolume);

        StringBuilder sb = new StringBuilder();

        sb.append(symbol);
        sb.append("\t");
        if (buyPrice != null) {
            sb.append(buyPrice);
        } else {
            sb.append("$0.00");
        }
        sb.append(" x ");
        sb.append(buyVolume);
        sb.append(" - ");
        if (sellPrice != null) {
            sb.append(sellPrice);
        } else {
            sb.append("$0.00");
        }
        sb.append(" x ");
        sb.append(sellVolume);
        sb.append(" [");
        sb.append(marketWidth);
        sb.append("] ");

        //printing
        System.out.println("*********** Current Market ***********");
        System.out.println("* "+sb.toString());
        System.out.println("**************************************");

        // Call the CurrentMarketPublisher's acceptCurrentMarket method
        CurrentMarketPublisher.getInstance().acceptCurrentMarket(symbol, buySide, sellSide);

    }


}
