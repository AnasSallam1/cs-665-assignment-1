/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 02/07/2026
 * File Name: Tea.java
 * Description: This class is responsible for creating a Tea drink.
 */

package edu.bu.met.cs665.models;

/**
 * This is the Tea class.
 * This class is responsible for representing a Tea drink.
 */
public class Tea extends Drink {

    private final String teaType; // Black Tea, Green Tea, or Yellow Tea

    /**
     * Create a Tea object using the type.
     *
     * @param teaType type of the tea drink as string
     */
    public Tea(String teaType) {
        this.teaType = teaType;
    }

    @Override
    public double price() {
        return 1.50; // Base price for tea
    }

    /*
     * Getter method for the coffee type
     */
    @Override
    public String getType() {
        return teaType;
    }
}
