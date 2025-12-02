package com.se450_assignement.project.entities.tracker;

import com.se450_assignement.project.entities.core.interfaces.CurrentMarketObserver;

import java.util.ArrayList;
import java.util.HashMap;

public class CurrentMarketPublisher {

    private static volatile CurrentMarketPublisher instance;
    private final HashMap<String, ArrayList<CurrentMarketObserver>> filters;

    private CurrentMarketPublisher() {
        filters = new HashMap<>();
    }


    public static CurrentMarketPublisher getInstance() {
        if (instance == null) {
            synchronized (CurrentMarketPublisher.class) {
                if (instance == null) {
                    instance = new CurrentMarketPublisher();
                }
            }
        }
        return instance;
    }


    //subscribe
    public void subscribeCurrentMarket(String symbol, CurrentMarketObserver cmo) {
        filters.computeIfAbsent(symbol, k -> new ArrayList<>()).add(cmo);
    }

    public void unSubscribeCurrentMarket(String symbol, CurrentMarketObserver cmo) {
        if (filters.containsKey(symbol)) {
            ArrayList<CurrentMarketObserver> observers = filters.get(symbol);
            observers.remove(cmo);
        }
    }

    // Accept a current market update and notify observers
    public void acceptCurrentMarket(String symbol, CurrentMarketSide buySide, CurrentMarketSide sellSide) {

        if (!filters.containsKey(symbol)) {
            return;
        }

        // Get the list of observers and notify each one
        ArrayList<CurrentMarketObserver> observers = filters.get(symbol);
        for (CurrentMarketObserver observer : observers) {
            observer.updateCurrentMarket(symbol, buySide, sellSide);
        }
    }
}
