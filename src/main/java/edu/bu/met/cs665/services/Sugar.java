/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 02/10/2026
 * File Name: Sugar.java
 * Description: This class is responsible for adding sugar to a drink.
 */

package edu.bu.met.cs665.services;

import edu.bu.met.cs665.models.Drink;

public class Sugar extends Condiment {

    // Sugar quantity
    private final int quantity;

    public Sugar(Drink drink, int quantity) {
        super(drink);
        // Validate sugar quantity. We make sure the quantity is between 0 and 3
        if (quantity < 0 || quantity > 3) {
            throw new IllegalArgumentException("Sugar quantity must be between 0 and 3.");
        }
        // Record sugar quantity
        this.quantity = quantity;
    }

    /**
     * This method returns the price of the drink with sugar added
     *
     * @return String
     */
    @Override
    public double price() {
        return drink.price() + (quantity * 0.50);
    }

    /**
     * This method returns the type of the drink with sugar added
     *
     * @return String
     */
    @Override
    public String getType() {
        return drink.getType() + " + Sugar (" + quantity + ")";
    }
}

