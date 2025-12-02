package com.se450_assignement.project.entities.tradables;

import com.se450_assignement.project.entities.core.BookSide;
import com.se450_assignement.project.entities.core.pricing.Price;
import com.se450_assignement.project.exceptions.DataValidationException;

public class Quote {

    private String user;
    private String product;
    private QuoteSide buySide;
    private QuoteSide sellSide;

    public Quote(String symbol, Price buyPrice, int buyVolume, Price sellPrice, int sellVolume, String userName) throws DataValidationException {

        this.setUser(userName);
        this.setProduct(symbol);
        this.setBuySide(userName, symbol, buyPrice, buyVolume, BookSide.BUY);
        this.setSellSide(userName, symbol, sellPrice, sellVolume, BookSide.SELL);

    }

    private void setSellSide(String userName, String symbol, Price sellPrice, int sellVolume, BookSide bookSide) throws DataValidationException {
        this.sellSide = new QuoteSide(userName, symbol, sellPrice, sellVolume, BookSide.SELL);
    }

    private void setBuySide(String userName, String symbol, Price buyPrice, int buyVolume, BookSide bookSide) throws DataValidationException {
        this.buySide = new QuoteSide(userName, symbol, buyPrice, buyVolume, BookSide.BUY);
    }


    private void setProduct(String productSymbol) throws DataValidationException {

        if (!productSymbol.matches("^[A-Za-z0-9.]{1,5}$")) {
            throw new DataValidationException("Product must be 1 to 5 letters/numbers, no spaces, no special characters");
        }
        this.product = productSymbol;

    }

    public QuoteSide getQuoteSide(BookSide sideIn) throws DataValidationException {
        if (sideIn == BookSide.BUY) {
            return buySide;
        } else if (sideIn == BookSide.SELL) {
            return sellSide;
        } else {
            throw new DataValidationException("Invalid BookSide: must be BUY or SELL.");
        }
    }

    public String getUser() {
        return this.user;
    }

    private void setUser(String user) throws DataValidationException {
        if (!user.matches("^[A-Za-z]{3}$")) {
            throw new DataValidationException("User  must be 3 letters, no spaces, no numbers, no special characters");
        }
        this.user = user;
    }

    public String getSymbol() {
        return this.product;
    }

    @Override
    public String toString() {
        return " " + getUser() +
                " " + getSymbol() +
                " " + buySide +
                " " + sellSide;
    }
}
