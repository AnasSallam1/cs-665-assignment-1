/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 02/10/2026
 * File Name: Milk.java
 * Description: This class is responsible for adding milk to a drink.
 */

package edu.bu.met.cs665.services;

import edu.bu.met.cs665.models.Drink;

public class Milk extends Condiment {

    // Milk quantity
    private final int quantity;

    public Milk(Drink drink, int quantity) {
        super(drink);
        // Validate milk quantity. We make sure the quantity is between 0 and 3
        if (quantity < 0 || quantity > 3) {
            throw new IllegalArgumentException("Milk quantity must be between 0 and 3.");
        }
        // Record milk quantity
        this.quantity = quantity;
    }

    /**
     * This method returns the price of the drink with mlik added
     *
     * @return String
     */
    @Override
    public double price() {
        return drink.price() + (quantity * 0.50);
    }

    /**
     * This method returns the type ofthe drink with milk added
     *
     * @return String
     */
    @Override
    public String getType() {
        return drink.getType() + " + Milk (" + quantity + ")";
    }
}

