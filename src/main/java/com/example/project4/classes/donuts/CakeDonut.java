
package com.example.project4.classes.donuts;
import com.example.project4.classes.MenuItem;

/**
 * Cake Donut meunu item specifications for flavor and quantity
 *
 * @author Himani Mehta, Vaishvi Patel
 */
public class CakeDonut extends MenuItem {

    private String flavor;
    public static final double COST = 2.19;

    /**
     * Constructor for Cake donut to initialize quantity ordered and flavor
     * @param quantity cake donuts ordered
     * @param flavor flavor of cake donut
     */
    public CakeDonut(int quantity, String flavor) {
        this.quantity = quantity;
        this.flavor = flavor;
    }

    /**
     * Price of cake donut
     * @return price of the amount of cake donuts ordered
     */
    @Override
    public double price() {
        return COST*quantity;
    }

    /**
     * @return String display of cake donuts with flavor and quantity specified
     */
    @Override
    public String toString() {
        return flavor + "(" + quantity + ")";
    }
}
