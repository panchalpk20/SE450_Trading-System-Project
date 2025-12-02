package com.se450_assignement.project.entities.core.pricing;

import com.se450_assignement.project.exceptions.InvalidPriceException;

import java.util.HashMap;
import java.util.Map;

public abstract class PriceFactory {

    private static final Map<Integer, Price> priceMap = new HashMap<>();

    //implementing flyweight
    public static Price makePrice(int value) {
        if(!priceMap.containsKey(value)){
            priceMap.put(value, new Price(value));
        }
        return priceMap.get(value);
    }

    public static Price makePrice(String strValue) throws InvalidPriceException {

        // check if string is valid
        if (strValue == null || strValue.trim().isEmpty())
            throw new InvalidPriceException("Cannot create Price from blank or null price value");

        //remove $ sign
        if (strValue.startsWith("$"))
            strValue = strValue.replace("$", "");

        //remove comma
        strValue = strValue.replace(",", "");

        boolean isNegative = strValue.contains("-");
        strValue = strValue.replace("-", "");

        if (strValue.contains(".")) {
            String[] splits = strValue.split("\\.");
            if (splits.length > 2){
                throw new InvalidPriceException("Only one decimal point is allowed");
            }
            String dollarPart = splits[0];
            String centPart = "";

            if (splits.length == 2) {
                if (splits[1].length() != 2) {
                    throw new InvalidPriceException("only two digits are allowed after decimal point");
                }
                centPart = splits[1];
            } else {
                // handling values like 12. or 4.
                centPart = "00";
            }

            int newVal = 0;
            try {
                newVal = Integer.parseInt(dollarPart + centPart);
            } catch (NumberFormatException e) {
                throw new InvalidPriceException("Illegal characters in price " + strValue);
            }

            if (isNegative) newVal = newVal * -1;
            return makePrice(newVal);

        } else {
            //without decimal

            int dollars = 0;
            try {
                dollars = Integer.parseInt(strValue);
            } catch (NumberFormatException e) {
                throw new InvalidPriceException("Illegal characters in price " + strValue);
            }
            int centValue;
            if (isNegative) {
                centValue = (dollars * -100);
            } else {
                centValue = (dollars * 100);
            }
            return makePrice(centValue);
        }

    }

}
