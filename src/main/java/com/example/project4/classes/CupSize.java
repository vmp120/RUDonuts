package com.example.project4.classes;

/**
 * Enum class of the coffee cup sizes
 *
 * @author  Himani Mehta, Vaishvi Patel
 */
public enum CupSize {
    SHORT(2.39, "Short"),
    TALL(2.99, "Tall"),
    GRANDE(3.59, "Grande"),
    VENTI(4.19, "Venti");

    private final double cost;
    private final String stringRep;

    /**
     * Constructor of cupsize specifying cost
     * @param cost cost depending on chosen cupSize
     * @param stringRep string representation of cupSize chosen
     */
    CupSize(double cost, String stringRep) {
        this.stringRep = stringRep;
        this.cost = cost;
    }

    /**
     * cost of cupsize
     * @return cost of cupsize
     */
    public double getCost() {
        return cost;
    }

    /**
     * String representation of cupsize chosen
     * @return String representation of cupsize chosen
     */
    public String getStringRep() {
        return stringRep;
    }

    /**
     * parsing cupsize
     * @param s string representation of cupSize
     * @return cupsize, otherwise null
     */
    public static CupSize parseCupSize(String s) {
        for(CupSize c : CupSize.values()) {
            if(c.getStringRep().equals(s)) {
                return c;
            }
        }
        return null;
    }
}
