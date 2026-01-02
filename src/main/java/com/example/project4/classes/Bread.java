package com.example.project4.classes;

/**
 * Enum class for the bread option in Sandwich menu item
 */
public enum Bread {
    BAGEL("Bagel"),
    WHEAT_BREAD("Wheat Bread"),
    SOURDOUGH("Sourdough");

    private final String stringRep;

    /**
     * Constructor for bread used in sandwich menu item
     * @param stringRep string representation of type of bread
     */
    Bread(String stringRep) {
        this.stringRep = stringRep;
    }

    /**
     * string representation of type of bread
     * @return string representation of type of bread
     */
    public String getStringRep() {
        return stringRep;
    }

    /**
     * parsing bread valuess
     * @param s String value of bread
     * @return bread object, null if not equal to one of the bread values
     */
    public static Bread parseBread(String s) {
        for(Bread b : Bread.values()) {
            if(b.getStringRep().equals(s)) {
                return b;
            }
        }
        return null;
    }
}
