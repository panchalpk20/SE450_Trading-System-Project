package com.se450_assignement.project.entities.tracker;

import com.se450_assignement.project.entities.core.pricing.Price;

public class CurrentMarketSide {
    private Price price;
    private int volume;

    public CurrentMarketSide(Price price, int volume) {
        setPrice(price);
        setVolume(volume);
    }

    private void setPrice(Price price) {
        this.price = price;
    }

    private void setVolume(int volume) {
        this.volume = volume;
    }

    public Price getPrice() {
        return price;
    }

    public int getVolume() {
        return volume;
    }

    @Override
    public String toString() {
        String s;
        if(price == null)  s = "$0.00" + "x" + volume;
        else s = price + "x" + volume;
        return s;
    }
}