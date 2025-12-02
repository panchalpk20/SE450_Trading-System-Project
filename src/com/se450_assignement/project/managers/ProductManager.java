package com.se450_assignement.project.managers;

import com.se450_assignement.project.dtos.TradableDTO;
import com.se450_assignement.project.entities.books.ProductBook;
import com.se450_assignement.project.entities.core.BookSide;
import com.se450_assignement.project.entities.core.interfaces.Tradable;
import com.se450_assignement.project.entities.tradables.Quote;
import com.se450_assignement.project.exceptions.DataValidationException;
import com.se450_assignement.project.exceptions.InvalidPriceException;

import java.util.*;

public class ProductManager {

    private static volatile ProductManager productManagerInstance;
    private HashMap<String, ProductBook> productBooks;

    private ProductManager() {
        this.productBooks = new HashMap<>();
    }

    public static ProductManager getInstance() {
        if (productManagerInstance == null) {
            // double locking
            synchronized (ProductManager.class) {
                if (productManagerInstance == null) {
                    productManagerInstance = new ProductManager();
                }
            }
        }
        return productManagerInstance;
    }

    public void addProduct(String symbol) throws DataValidationException {
        if (symbol == null)
            throw new DataValidationException("Symbol cannot be null.");

        if (symbol.trim().isEmpty())
            throw new DataValidationException("Symbol cannot be empty.");

        ProductBook newProductbook = new ProductBook(symbol);
        productBooks.put(symbol, newProductbook);
    }


    public ProductBook getProductBook(String symbol) throws DataValidationException {
        if (symbol == null)
            throw new DataValidationException("Symbol cannot be null.");

        if (symbol.trim().isEmpty())
            throw new DataValidationException("Symbol cannot be empty.");

        ProductBook productBook = productBooks.get(symbol);
        if (productBook == null)
            throw new DataValidationException("no product book for symbol " + symbol);

        return productBook;

    }

    public String getRandomProduct() {
        List<String> keys = new ArrayList<>(productBooks.keySet());
        Random random = new Random();
        return keys.get(random.nextInt(keys.size()));
    }

    public TradableDTO addTradable(Tradable o) throws DataValidationException, InvalidPriceException {
        if (o == null) throw new DataValidationException("Cannot add null tradable");

        String symbol = o.getProduct();

        ProductBook currProdBook = productBooks.get(symbol);
        if (currProdBook == null)
            throw new DataValidationException("no product book for symbol " + symbol);

        TradableDTO a = currProdBook.add(o);

        TradableDTO tradableDTO = new TradableDTO(o);
        UserManager.getInstance().updateTradable(o.getUser(), tradableDTO);

        return tradableDTO;
    }


    public TradableDTO[] addQuote(Quote q) throws DataValidationException, InvalidPriceException {
        if (q == null) {
            throw new DataValidationException("Quote cannot be null");
        }
        String symbol = q.getSymbol();
        ProductBook currProdBook = productBooks.get(symbol);
        if (currProdBook == null)
            throw new DataValidationException("no product book for symbol " + symbol);

        currProdBook.removeQuotesForUser(q.getUser());

        TradableDTO buyTradableDto = addTradable(q.getQuoteSide(BookSide.BUY));
        TradableDTO sellTradableDto = addTradable(q.getQuoteSide(BookSide.SELL));

        return new TradableDTO[]{buyTradableDto, sellTradableDto};
    }

    public TradableDTO cancel(TradableDTO o) throws DataValidationException, InvalidPriceException {
        if (o == null)
            throw new DataValidationException("TradableDto cannot be null");

        String symbol = o.product();
        ProductBook currProdBook = productBooks.get(symbol);
        if (currProdBook == null)
            throw new DataValidationException("no product book for symbol " + symbol);

        TradableDTO cancelled;
        try {
            cancelled = currProdBook.cancel(o.side(), o.tradableId());
        } catch (DataValidationException e) {
            System.out.println("Failed to cancel: " + e.getMessage());
            return null;
        }

        return cancelled;
    }


    public TradableDTO[] cancelQuote(String symbol, String user) throws DataValidationException, InvalidPriceException {
        if (symbol == null || user == null) {
            throw new DataValidationException("User or Symbol cannot be null");
        }
        if (symbol.trim().isEmpty() || user.trim().isEmpty()) {
            throw new DataValidationException("User or Symbol cannot be null");
        }

        ProductBook currProdBook = productBooks.get(symbol);
        if (currProdBook == null)
            throw new DataValidationException("no product book for symbol " + symbol);

        TradableDTO[] removedQuotes = currProdBook.removeQuotesForUser(user);
        return removedQuotes;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, ProductBook> entry : productBooks.entrySet()) {
            sb.append("\n");
            sb.append(entry.getValue().toString());

        }

        return sb.toString();
    }
}
