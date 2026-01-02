package com.example.project4.classes;
import java.util.ArrayList;

/**
 * Order class to organize all orders placed within an arraylist, and allocate order numbers
 *
 * @author Vaishvi Patel, Himani Mehta
 */
public class Order {
    private int orderNumber;
    private ArrayList<MenuItem> items;

    /**
     * Constructor for order class to set order numbers to 0 and initialize arraylist
     */
    public Order() {
        orderNumber = 0;
        items = new ArrayList<>();
    }

    /**
     * Getter to return order number
     * @return order number
     */
    public int getOrderNumber() {
        return orderNumber;
    }

    /**
     * Setter to set order number
     * @param orderNumber order number to be set
     */
    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    /**
     * Getter for menu items from arraylist
     * @return menu item from arraylist
     */
    public ArrayList<MenuItem> getItems() {
        return items;
    }
}
