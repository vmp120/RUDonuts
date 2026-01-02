package com.example.project4.classes.donuts;
import com.example.project4.classes.MenuItem;

/**
 * DonutHole menu item functionality with flavor and quantity specifications
 *
 * @author Himani Mehta, Vaishvi Patel
 */
public class DonutHole extends MenuItem {

    private String flavor;
    public static final double COST = 0.39;

    /**
     * Constructor for DonutHole to initialize item quantity and flavor
     * @param quantity donutholes ordered
     * @param flavor flavor of donuthole
     */
    public DonutHole(int quantity, String flavor) {
        this.quantity = quantity;
        this.flavor = flavor;
    }

    /**
     * Calculate price for donut hole depending on cost and quantity
     * @return price of donut holes ordered
     */
    @Override
    public double price() {
        return COST*quantity;
    }

    /**
     * String representation of donut holes
     * @return String representation of donut holes
     */
    @Override
    public String toString() {
        return flavor + "(" + quantity + ")";
    }
}
