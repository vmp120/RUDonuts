package com.example.project4.classes;

/**
 * Enum class for proteins to be added to sandwich
 *
 * @author Vaishvi Patel, Himani Mehta
 */
public enum Protein {
    BEEF(12.99, "Beef"),
    CHICKEN(10.99, "Chicken"),
    SALMON(14.99, "Salmon");

    private final double cost;
    private final String stringRep;

    /**
     * Constructor for protein depending on protein chosen and cost
     * @param cost cost of protein chosen
     * @param stringRep string representation of protein chosen
     */
    Protein(double cost, String stringRep) {
        this.cost = cost;
        this.stringRep = stringRep;
    }

    /**
     * Cost of protein
     * @return cost of protein
     */
    public double getCost() {
        return cost;
    }

    /**
     * getter for string representation of proten
     * @return string representation of protein
     */
    public String getStringRep() {
        return stringRep;
    }

    /**
     * Parsing protein
     * @param s String representation of protein
     * @return protein item, null otherwise
     */
    public static Protein parseProtein(String s) {
        for(Protein p : Protein.values()) {
            if(p.getStringRep().equals(s)) {
                return p;
            }
        }
        return null;
    }
}
