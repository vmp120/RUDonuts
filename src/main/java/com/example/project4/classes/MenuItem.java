package com.example.project4.classes;

/**
 * Abstract class representing each menu item and essential specifications of quantity and price
 * @author Vaishvi Patel, Himani Mehta
 */
public abstract class MenuItem {
    protected int quantity;

    /**
     * Returns the price of the MenuItem object
     * To be implemented by subtypes
     * @return the price of the MenuItem subtype object
     */
    public abstract double price();

    /**
     * Getter method to return quantity of menuitems
     * @return number of menu items ordered
     */
    public int getQuantity() {
        return quantity;
    }

}


