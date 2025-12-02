package com.se450_assignement.project.entities.tradables;

import com.se450_assignement.project.dtos.TradableDTO;
import com.se450_assignement.project.entities.core.BookSide;
import com.se450_assignement.project.entities.core.interfaces.Tradable;
import com.se450_assignement.project.entities.core.pricing.Price;
import com.se450_assignement.project.exceptions.DataValidationException;

public class Order implements Tradable {

    private String user;
    private String product;
    private Price price;
    private BookSide side;
    private int originalVolume;
    private int remainingVolume;
    private int cancelledVolume;
    private int filledVolume;
    private String id;

    public Order(String user,
                 String product,
                 Price price,
                 int originalVolume,
                 BookSide side
    )
            throws DataValidationException {

        setUser(user);
        setProduct(product);
        setPrice(price);
        setSide(side);
        setOriginalVolume(originalVolume);
        setRemainingVolume(originalVolume); // original
        setCancelledVolume(0); //starting 0
        setFilledVolume(0); // 0
        setId();
    }

    // private Setters

    private void setId() {
        this.id = generateId();
    }

    private void setUser(String user) throws DataValidationException {
        user = user.toUpperCase();
        if (!user.matches("^[A-Za-z]{3}$")) {
            throw new DataValidationException("User  must be 3 letters, no spaces, no numbers, no special characters");
        }
        this.user = user;
    }

    private void setProduct(String product) throws DataValidationException {
        if (!product.matches("^[A-Za-z0-9.]{1,5}$")) {

            throw new DataValidationException("must from 1 to 5 letters/numbers, they can also have a period");
        }
        this.product = product;
    }

    private void setPrice(Price price) throws DataValidationException {
        if (price == null) {
            throw new DataValidationException("Price cannot be null");
        }
        this.price = price;
    }

    private void setSide(BookSide side) throws DataValidationException {
        if (side == null) {
            throw new DataValidationException("book side cannot be null.");
        }
        this.side = side;
    }

    private void setOriginalVolume(int originalVolume) throws DataValidationException {
        if (originalVolume >= 10000) {
            throw new DataValidationException("quantity of stock being ordered(originalVolume) should be less than 10,000");
        } else if (originalVolume <= 0) {
            throw new DataValidationException("quantity of stock being ordered(originalVolume) should be greater than 0");
        }
        this.originalVolume = originalVolume;
    }

    /// public Setters //
    // changeable
    @Override
    public void setCancelledVolume(int newCancelledVolume) {
        this.cancelledVolume = newCancelledVolume;
    }

    // changeable
    @Override
    public void setRemainingVolume(int newRemainingVolume) {
        this.remainingVolume = newRemainingVolume;
    }

    // changeable
    @Override
    public void setFilledVolume(int newFilledVolume) {
        this.filledVolume = newFilledVolume;
    }

    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public int getRemainingVolume() {
        return this.remainingVolume;
    }

    @Override
    public int getCancelledVolume() {
        return this.cancelledVolume;
    }

    @Override
    public Price getPrice() {
        return this.price;
    }

    @Override
    public int getFilledVolume() {
        return this.filledVolume;
    }

    @Override
    public BookSide getSide() {
        return this.side;
    }

    @Override
    public String getUser() {
        return this.user;
    }

    @Override
    public String getProduct() {
        return this.product;
    }

    @Override
    public int getOriginalVolume() {
        return this.originalVolume;
    }


    @Override
    public TradableDTO makeTradableDTO() {
        TradableDTO tradableDTO = new TradableDTO(this);
        return tradableDTO;
    }

    // helper function
    private String generateId() {
// Thi be generated as: user + product + price (String) + nanotime (from System.nanoTime()).
        return this.getUser() + this.getProduct() + this.getPrice().toString() + System.nanoTime();
    }

    @Override
    public String toString() {
        return user + " " + side + " side order for " + product + ": Price: " + price.toString() +
                ", Orig Vol:  " + originalVolume +
                ", Rem Vol:  " + remainingVolume +
                ", Fill Vol:  " + filledVolume +
                ", Cxl'd " + cancelledVolume +
                ", ID: " + id;
    }
}

