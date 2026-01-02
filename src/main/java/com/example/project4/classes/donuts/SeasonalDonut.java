package com.example.project4.classes.donuts;
import com.example.project4.classes.MenuItem;

/**
 * Seasonal Donut menu item functionality with flavor and quantity specifications
 *  *
 *  * @author Himani Mehta, Vaishvi Patel
 */
public class SeasonalDonut extends MenuItem {

    private String flavor;
    public static final double COST = 2.49;

    /**
     * Constructor for Seasonal Donut initializing quantity ordered and flavor
     * @param quantity Seasonal Donuts ordered
     * @param flavor flavor ordered
     */
    public SeasonalDonut(int quantity, String flavor) {
        this.quantity = quantity;
        this.flavor = flavor;
    }

    /**
     * Calculate price of seasonal donuts depending on quantity
     * @return Calculate price of seasonal donuts depending on quantity
     */
    @Override
    public double price() {
        return COST*quantity;
    }

    /**
     * toString representation of SeasonalDonuts ordered
     * @return toString representation of SeasonalDonuts ordered
     */
    @Override
    public String toString() {
        return flavor + "(" + quantity + ")";
    }
}
