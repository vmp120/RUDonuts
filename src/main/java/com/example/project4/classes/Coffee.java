package com.example.project4.classes;
import java.util.ArrayList;

/**
 * Coffee class including specifications on order type, customizations, etc.
 *
 * @author Himani Mehta, Vaishvi Patel
 */
public class Coffee extends MenuItem {

    private CupSize size;
    private ArrayList<AddIns> addIns;

    /**
     * Constructor for coffee class including number of coffees ordered, size of coffee, and addIns
     * @param quantity number of coffees ordered
     * @param size size of coffee ordered
     * @param addIns addIns from the enum class specifying if addIns wanted
     */
    public Coffee(int quantity, CupSize size, ArrayList<AddIns> addIns) {
        this.quantity = quantity;
        this.size = size;
        this.addIns = addIns;
    }

    /**
     * Calculates price of coffee depending on addInds
     * @return total price of coffee considering addIns
     */
    @Override
    public double price() {
        double totalPrice = 0;
        for(AddIns a: addIns) {
            totalPrice += a.getCost();
        }
        totalPrice += size.getCost();
        return totalPrice*quantity;
    }

    /**
     * toString representation of coffee including customizations
     * @return toString representation of coffee
     */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder(size.getStringRep() + " [ ");
        if(!addIns.isEmpty()) {
            for(AddIns a : addIns) {
                s.append(a.getStringRep()).append(" ");
            }
            s.append("] (").append(quantity).append(")");
        }
        else {
            s.append("Black ]");
        }
        return s.toString();
    }
}
