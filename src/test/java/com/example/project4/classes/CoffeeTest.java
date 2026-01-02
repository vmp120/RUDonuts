package com.example.project4.classes;

import org.junit.Test;

import java.util.ArrayList;
import static org.junit.Assert.*;

/**
 * JUnit tests for Coffee class
 * @author Vaishvi Patel, Himani Mehta
 */
public class CoffeeTest {

    /**
     * Test 1 for Coffee class
     * Size: Tall
     * AddIns: Milk, Vanilla
     * Expected Price: $3.49
     */
    @Test
    public void test1() {
        ArrayList<AddIns> addins = new ArrayList<>();
        addins.add(AddIns.MILK);
        addins.add(AddIns.VANILLA);
        Coffee c1 = new Coffee(1, CupSize.TALL, addins);
        double price = c1.price();
        assertEquals(3.49, price, 0.01);
    }

    /**
     * Test 2 for Coffee class
     * Size: Venti
     * AddIns: Milk, Caramel, Whipped Cream
     * Expected Price: $4.94
     */
    @Test
    public void test2() {
        ArrayList<AddIns> addIns = new ArrayList<>();
        addIns.add(AddIns.CARAMEL);
        addIns.add(AddIns.WHIPPED_CREAM);
        addIns.add(AddIns.MILK);
        Coffee c2 = new Coffee(1, CupSize.VENTI, addIns);
        double price = c2.price();
        assertEquals(4.94, price, 0.01);
    }

    /**
     * Test 3 for Coffee class
     * Size: Grande
     * AddIns: Mocha, Whipped Cream
     * Expected Price: $4.09
     */
    @Test
    public void test3() {
        ArrayList<AddIns> addIns = new ArrayList<>();
        addIns.add(AddIns.MOCHA);
        addIns.add(AddIns.WHIPPED_CREAM);
        Coffee c3 = new Coffee(1, CupSize.GRANDE, addIns);
        double price = c3.price();
        assertEquals(4.09, price, 0.01);
    }
}