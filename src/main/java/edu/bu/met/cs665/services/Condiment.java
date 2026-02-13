/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 02/10/2026
 * File Name: Condiment.java
 * Description: This class is responsible for adding condiments (Milk, Sugra) to a drink.
 */

package edu.bu.met.cs665.services;

import edu.bu.met.cs665.models.Drink;

public abstract class Condiment extends Drink {

    // Drink object
    protected Drink drink;

    // Constructor
    public Condiment(Drink drink) {
        this.drink = drink;
    }

    @Override
    public abstract String getType();

    @Override
    public abstract double price();
}

