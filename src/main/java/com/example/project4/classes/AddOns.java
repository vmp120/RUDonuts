package com.example.project4.classes;

/**
 * AddOns class for sandwich menu item
 *
 * @author Vaishvi Patel, Himani
 */
public enum AddOns {
    CHEESE(1.00, "Cheese"),
    LETTUCE(0.3, "Lettuce"),
    TOMATOES(0.3, "Tomatoes"),
    ONIONS(0.3, "Onions");

    private final double cost;
    private final String stringRep;

    /**
     * AddOns constructor for sandwich menu item
     * @param cost cost of addon
     * @param stringRep string representation of menu item
     */
    AddOns(double cost, String stringRep) {
        this.cost = cost;
        this.stringRep = stringRep;
    }

    /**
     * Cost of addon
     * @return cost of addon
     */
    public double getCost() {
        return cost;
    }

    /**
     * String representation of addon
     * @return String representation of addon
     */
    public String getStringRep() {
        return stringRep;
    }

}
