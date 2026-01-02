package com.example.project4.classes.donuts;
import com.example.project4.classes.MenuItem;

/**
 * Yeast Donut menu item functionality with flavor and quantity specifications
 *
 * @author Himani Mehta, Vaishvi Patel
 */
public class YeastDonut extends MenuItem {

    private String flavor;
    public static final double COST = 1.99;

    /**
     * Constructor to initialize yeast donut quantity ordered and specifications
     * @param quantity number of yeast donuts ordered
     * @param flavor flavor ordered
     */
    public YeastDonut(int quantity, String flavor) {
        this.quantity = quantity;
        this.flavor = flavor;
    }

    /**
     * Calculate cost of yeast donut ordered depending on quantity
     * @return price of donut
     */
    @Override
    public double price() {
        return COST*quantity;
    }

    /**
     * toString representation of donut and quantity ordered
     * @return toString representation of donut and quantity ordered
     */
    @Override
    public String toString() {
        return flavor + "(" + quantity + ")";
    }
}
