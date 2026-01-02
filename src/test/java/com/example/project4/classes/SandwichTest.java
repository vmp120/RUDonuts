package com.example.project4.classes;

import org.junit.Test;
import java.util.ArrayList;
import static org.junit.Assert.*;

/**
 * JUnit tests for Sandwich class
 */
public class SandwichTest {

    /**
     * Test 1 for Sandwich class
     * Protein: Beef
     * Add ons: Cheese, Onions
     * Expected Price: $14.29
     */
    @Test
    public void test1() {
        ArrayList<AddOns> addOns = new ArrayList<>();
        addOns.add(AddOns.CHEESE);
        addOns.add(AddOns.ONIONS);
        Sandwich s1 = new Sandwich(1, Bread.WHEAT_BREAD, Protein.BEEF, addOns);
        double price = s1.price();
        assertEquals(14.29, price, 0.01);
    }

    /**
     * Test 2 for Sandwich class
     * Protein: Chicken
     * Add ons: Lettuce, Tomatoes, Onions
     * Expected Price: $11.89
     */
    @Test
    public void test2() {
        ArrayList<AddOns> addOns = new ArrayList<>();
        addOns.add(AddOns.LETTUCE);
        addOns.add(AddOns.TOMATOES);
        addOns.add(AddOns.ONIONS);
        Sandwich s2 = new Sandwich(1, Bread.SOURDOUGH, Protein.CHICKEN, addOns);
        double price = s2.price();
        assertEquals(11.89, price, 0.01);
    }
}