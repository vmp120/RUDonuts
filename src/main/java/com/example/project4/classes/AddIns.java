package com.example.project4.classes;

/**
 * Enum class for addins for coffee
 *
 * @author Vaishvi Patel, Himani Mehta
 */
public enum AddIns {
    WHIPPED_CREAM(0.25, "Whipped Cream"),
    VANILLA(0.25, "Vanilla"),
    MILK(0.25, "2% Milk"),
    CARAMEL(0.25, "Caramel"),
    MOCHA(0.25, "Mocha");

    private final double cost;
    private final String stringRep;

    /**
     * Constructor for enum addIns for coffee
     * @param cost cost of addin
     * @param stringRep string representation of addIn
     */
    AddIns(double cost, String stringRep) {
        this.stringRep = stringRep;
        this.cost = cost;
    }

    /**
     * Cost of addin
     * @return cost of addin
     */
    public double getCost() {
        return cost;
    }

    /**
     * string representation of addIn
     * @return string representation of addIn
     */
    public String getStringRep() {
        return stringRep;
    }

}
