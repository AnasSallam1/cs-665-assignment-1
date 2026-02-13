/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 02/07/2026
 * File Name: Coffee.java
 * Description: This class is responsible for creating a Coffee drink.
 */

package edu.bu.met.cs665.models;

/**
 * This is the Coffee class.
 * This class is responsible for representing a Coffee drink.
 */
public class Coffee extends Drink {

    private final String coffeeType; // Espresso, Americano, Latte Macchiato

    /**
     * Create a Coffee object using the type.
     *
     * @param coffeeType type of the coffee drink as string
     */
    public Coffee(String coffeeType) {
        this.coffeeType = coffeeType;
    }

    @Override
    public double price() {
        return 2.00; // Base price for coffee
    }

    /*
     * Getter method for the coffee type
     */
    @Override
    public String getType() {
        return coffeeType;
    }
}
