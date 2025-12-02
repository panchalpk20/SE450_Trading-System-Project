package com.se450_assignement.project.entities.core.pricing;

import com.se450_assignement.project.exceptions.InvalidPriceException;
import  java.text.NumberFormat;
import java.util.Locale;

public class Price implements Comparable<Price> {

    private final int priceInCents;

    public Price(int priceInCents) {
        this.priceInCents = priceInCents;
    }

    public boolean isNegative(){
        return priceInCents < 0;
    }

    public Price add(Price p) throws InvalidPriceException{
        if(p == null) throw new InvalidPriceException("Cannot add with null price");

        Price newPrice = PriceFactory.makePrice(this.priceInCents + p.priceInCents);
        return newPrice;
    }

    public Price subtract(Price p) throws InvalidPriceException{
        if(p == null) throw new InvalidPriceException("Cannot add with null price");

        Price newPrice = PriceFactory.makePrice(this.priceInCents - p.priceInCents);
        return newPrice;
    }

    public Price multiply(int n){
        Price newPrice = PriceFactory.makePrice(this.priceInCents * n);
        return newPrice;
    }

    public boolean greaterOrEqual(Price p) throws InvalidPriceException{
        if(p == null) throw new InvalidPriceException("Cannot compare with null price");
        return this.priceInCents >= p.priceInCents;
    }

    public boolean lessOrEqual(Price p) throws InvalidPriceException{
        if(p == null) throw new InvalidPriceException("Cannot compare with null price");
        return this.priceInCents <= p.priceInCents;
    }

    public boolean greaterThan(Price p) throws InvalidPriceException{
        if(p == null) throw new InvalidPriceException("Cannot compare with null price");
        return this.priceInCents > p.priceInCents;
    }

    public boolean lessThan(Price p) throws InvalidPriceException{
        if(p == null) throw new InvalidPriceException("Cannot compare with null price");
        return this.priceInCents < p.priceInCents;
    }

    @Override
    public int compareTo(Price p) {
        if (p == null) {
            return -1;
        }else {
            return this.priceInCents - p.priceInCents;
        }
    }

    @Override
    public String toString() {
        NumberFormat nf = NumberFormat.getInstance(Locale.US);
        nf.setMinimumFractionDigits(2);
        String val = "$"+nf.format(this.priceInCents/100.0);
        return val;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Price price = (Price) obj;
        return priceInCents == price.priceInCents;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(priceInCents);
    }
}


