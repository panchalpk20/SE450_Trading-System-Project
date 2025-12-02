package com.se450_assignement.project.entities.core.interfaces;

import com.se450_assignement.project.dtos.TradableDTO;
import com.se450_assignement.project.entities.core.BookSide;
import com.se450_assignement.project.entities.core.pricing.Price;

public interface Tradable {

    String getId();

    int getRemainingVolume();

    void setCancelledVolume(int newVol);

    int getCancelledVolume();

    void setRemainingVolume(int newVol);

    TradableDTO makeTradableDTO();

    Price getPrice();

    void setFilledVolume(int newVol);

    int getFilledVolume();

    BookSide getSide();

    String getUser();

    String getProduct();

    int getOriginalVolume();

}
