/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 02/11/2026
 * File Name: Drink.java
 * Description: This class is responsible for creating a drink.
 */

package edu.bu.met.cs665.controllers;

import edu.bu.met.cs665.models.*;
import edu.bu.met.cs665.services.Milk;
import edu.bu.met.cs665.services.Sugar;

public class Machine {

    public Drink craftDrink(String type, String category, int milkQty, int sugarQty) {
        // Validate the condiments quantities (0 <= milkQty <= 3, 0 <= sugarQty <= 3)
        if (!validateCondiments(milkQty, sugarQty)) {
            throw new IllegalArgumentException("Invalid condiment quantities.");
        }
        // Create a drink object based on the category
        Drink drink;
        // Case 1: Coffee
        if (category.equalsIgnoreCase("coffee")) {
            drink = new Coffee(type);
            // Case 2: Tea
        } else if (category.equalsIgnoreCase("tea")) {
            drink = new Tea(type);
        } else {
            throw new IllegalArgumentException("Invalid drink category.");
        }

        // Add milk and sugar to the drink
        if (milkQty > 0) {
            drink = new Milk(drink, milkQty);
        }
        if (sugarQty > 0) {
            drink = new Sugar(drink, sugarQty);
        }
        return drink;
    }

    /**
     * This method validates the milk and sugar quantities
     *
     * @return boolean
     */
    public boolean validateCondiments(int milkQty, int sugarQty) {
        return milkQty >= 0 && milkQty <= 3 && sugarQty >= 0 && sugarQty <= 3;
    }
}

