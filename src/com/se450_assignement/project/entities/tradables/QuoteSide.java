package com.se450_assignement.project.entities.tradables;

import com.se450_assignement.project.dtos.TradableDTO;
import com.se450_assignement.project.entities.core.BookSide;
import com.se450_assignement.project.entities.core.interfaces.Tradable;
import com.se450_assignement.project.entities.core.pricing.Price;
import com.se450_assignement.project.exceptions.DataValidationException;

import javax.imageio.metadata.IIOInvalidTreeException;

public class QuoteSide implements Tradable {


    private String id;
    private String user;
    private String product;
    private int originalVolume;
    private int filledVolume;
    private int cancelledVolume;
    private int remainingVolume;
    private Price price;
    private BookSide bookSide;


    public QuoteSide(String user, String product, Price price, int originalVolume, BookSide side) throws DataValidationException {
        setUser(user);
        setProduct(product);
        setPrice(price);
        setOriginalVolume(originalVolume);
        setRemainingVolume(originalVolume);
        setCancelledVolume(0);
        setFilledVolume(0);
        setBookSide(side);
        setId(generateId(this.user, this.product, this.price));

    }


    private void setId(String id) throws DataValidationException {
        if(id == null){
            throw new DataValidationException("user id cannot be null");
        }
        this.id = id;
    }


    private void setUser(String user) throws DataValidationException {
        if (user == null || !user.matches("[A-Z]{3}")) {
            throw new DataValidationException("User must be a 3-letter uppercase code.");
        }
        this.user = user;
    }

    private void setProduct(String product) throws DataValidationException {
        if (product == null || !product.matches("[A-Z0-9.]{1,5}")) {
            throw new DataValidationException("Product must be 1-5 alphanumeric characters, optionally with a period.");
        }
        this.product = product;
    }

    private void setPrice(Price price) throws DataValidationException {
        if (price == null) {
            throw new DataValidationException("Price cannot be null.");
        }
        this.price = price;
    }

    private void setOriginalVolume(int originalVolume) throws DataValidationException {
        if (originalVolume <= 0 || originalVolume >= 10000) {
            throw new DataValidationException("Original volume must be greater than 0 and less than 10,000.");
        }
        this.originalVolume = originalVolume;
    }

    public void setBookSide(BookSide bookSide) throws DataValidationException {
        if (bookSide == null)
            throw new DataValidationException("Bookside cannot be null");
        this.bookSide = bookSide;
    }


    @Override
    public void setFilledVolume(int newFilledVolume) {
        this.filledVolume = newFilledVolume;
    }

    @Override
    public void setCancelledVolume(int newCancelledVolume) {
       this.cancelledVolume = newCancelledVolume;
    }

    @Override
    public void setRemainingVolume(int newVol) {
        this.remainingVolume = newVol;
    }

    // making dto
    @Override
    public TradableDTO makeTradableDTO() {
        TradableDTO tradableDTO = new TradableDTO(this);
        return tradableDTO;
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
        return this.bookSide;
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

    // helper
    private String generateId(String user, String product, Price price) {
        return user + product + price.toString() + System.nanoTime();
    }

    @Override
    public String toString() {
        return user + " " + bookSide + " side quote for " + product + ": Price: " + price.toString() +
                ", Orig Vol: " + originalVolume +
                ", Rem Vol: " + remainingVolume +
                ", Fill Vol: " + filledVolume +
                ", Cxl'd Vol: " + cancelledVolume +
                ", ID: " + id;
    }

}
