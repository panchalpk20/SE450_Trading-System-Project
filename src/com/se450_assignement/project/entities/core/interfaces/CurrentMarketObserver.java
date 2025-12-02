package com.se450_assignement.project.entities.core.interfaces;

import com.se450_assignement.project.entities.tracker.CurrentMarketSide;

public interface CurrentMarketObserver {
    void updateCurrentMarket(String symbol, CurrentMarketSide buySide, CurrentMarketSide sellSide);
}
