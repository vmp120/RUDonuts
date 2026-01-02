package com.example.project4.classes;
import java.util.ArrayList;

/**
 * Sandwich class for sandwich menu item to specify addons, bread, and protein enum selections
 *
 * @author Vaishvi Patel, Himani Mehta
 */
public class Sandwich extends MenuItem {
    protected Bread bread;
    protected Protein protein;
    protected ArrayList<AddOns> addOns;

    /**
     * Sandwich constructor to put the sandwich customizations together
     * @param quantity sandwiches ordered
     * @param bread sandwich bread
     * @param protein sandwich protein
     * @param addOns addOns if chosen
     */
    public Sandwich(int quantity, Bread bread, Protein protein, ArrayList<AddOns> addOns) {
        this.quantity = quantity;
        this.bread = bread;
        this.protein = protein;
        this.addOns = addOns;
    }

    /**
     * calculate price of sandwich considering attributes
     * @return total price of sandwich ordered
     */
    @Override
    public double price() {
        double totalPrice = 0;
        for(AddOns a : addOns) {
            totalPrice += a.getCost();
        }
        totalPrice += protein.getCost();
        return totalPrice*quantity;
    }

    /**
     * toString representation of sandwich made
     * @return toString representation of sandwich made
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder(bread.getStringRep() + ", " + protein.getStringRep() + " + [ ");
        for(AddOns a : addOns) {
            s.append(a.getStringRep()).append(" ");
        }
        s.append("] (").append(quantity).append(")");
        return s.toString();
    }
}
