/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 02/06/2026
 * File Name: Drink.java
 * Description: This class is responsible for creating a Drink object.
 */

package edu.bu.met.cs665.models;

/**
 * This is the Drink class.
 * This class is responsible for representing a Drink.
 */
public abstract class Drink {
    // Drink type
    protected String type = "Hot Drink";

    /**
     * Getter method for the drink type
     *
     * @return The type of this drink
     */
    public String getType() {
        return type;
    }

    public abstract double price();
}
