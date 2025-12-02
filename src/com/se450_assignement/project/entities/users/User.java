package com.se450_assignement.project.entities.users;

import com.se450_assignement.project.dtos.TradableDTO;
import com.se450_assignement.project.entities.core.interfaces.CurrentMarketObserver;
import com.se450_assignement.project.entities.tracker.CurrentMarketSide;
import com.se450_assignement.project.exceptions.DataValidationException;

import java.util.HashMap;
import java.util.Map;

public class User implements CurrentMarketObserver {

    private String userId;
    private Map<String, TradableDTO> tradables;
    private HashMap<String, CurrentMarketSide[]> currentMarkets;


    public User(String userId) throws DataValidationException {
        setUserId(userId);
        this.tradables = new HashMap<>();
        this.currentMarkets = new HashMap<>();
    }


    public String getUserId() {
        return userId;
    }

    private void setUserId(String userId) throws DataValidationException {

        if (userId == null) throw new DataValidationException("UserId cannot be null");
        if (!userId.matches("[A-Z]{3}")) throw new DataValidationException("User must be a 3-letter uppercase code.");

        this.userId = userId;
    }

    public void updateTradable(TradableDTO o) {
        // If the TradableDTO passed in is null, do nothing.
        if (o == null) return;

        if (tradables.containsKey(o.tradableId())) {
            tradables.replace(o.tradableId(), o);
        } else {
            tradables.put(o.tradableId(), o);
        }

    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("  User Id: ").append(userId).append("\n");

        for (Map.Entry<String, TradableDTO> entry : tradables.entrySet()) {
            TradableDTO tradable = entry.getValue();
            sb.append("\tProduct: ")
                    .append(tradable.product()).append(", ")
                    .append("Price: ").append(tradable.price()).append(", ")
                    .append("OriginalVolume: ").append(tradable.originalVolume()).append(", ")
                    .append("RemainingVolume: ").append(tradable.remainingVolume()).append(", ")
                    .append("CancelledVolume: ").append(tradable.cancelledVolume()).append(", ")
                    .append("FilledVolume: ").append(tradable.filledVolume()).append(", ")
                    .append("User: ").append(tradable.user()).append(", ")
                    .append("Side: ").append(tradable.side()).append(", ")
                    .append("Id: ").append(tradable.tradableId())
                    .append("\n");
        }

        return sb.toString();
    }

    @Override
    public void updateCurrentMarket(String symbol, CurrentMarketSide buySide, CurrentMarketSide sellSide) {
        CurrentMarketSide[] currentMarketSides = new CurrentMarketSide[]{buySide, sellSide};
        currentMarkets.put(symbol, currentMarketSides);
    }


    public String getCurrentMarkets(){

        StringBuilder sb = new StringBuilder();
        for(Map.Entry<String, CurrentMarketSide[]> e : currentMarkets.entrySet()){
            sb.append(e.getKey()).append("\t ");
                    sb.append(e.getValue()[0]);
                    sb.append(" - ");
                    sb.append(e.getValue()[1]);
                    sb.append("\n");
        }

        return sb.toString();
    }

}

