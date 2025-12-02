package com.se450_assignement.project.dtos;

import com.se450_assignement.project.entities.core.BookSide;
import com.se450_assignement.project.entities.core.interfaces.Tradable;
import com.se450_assignement.project.entities.core.pricing.Price;

public record TradableDTO(
        String user,
        String product,
        Price price,
        int originalVolume,
        int remainingVolume,
        int cancelledVolume,
        int filledVolume,
        BookSide side,
        String tradableId
) {
    public TradableDTO(Tradable tradable) {
        this(
                tradable.getUser(),
                tradable.getProduct(),
                tradable.getPrice(),
                tradable.getOriginalVolume(),
                tradable.getRemainingVolume(),
                tradable.getCancelledVolume(),
                tradable.getFilledVolume(),
                tradable.getSide(),
                tradable.getId()
        );
    }
}
