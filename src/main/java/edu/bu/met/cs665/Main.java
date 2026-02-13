/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 02/10/2026
 * File Name: Main.java
 * Description: This is Main class.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.controllers.Machine;
import edu.bu.met.cs665.models.Drink;

/**
 * This is the Main class.
 */
public class Main {

  /**
   * A main method to run examples.
   */
  public static void main(String[] args) {

    Machine machine = new Machine();

    /*
     * Create a Coffee drink with 2 milks and 1 sugar.
     */
    Drink drink1 = machine.craftDrink(
            "Espresso",
            "coffee",
            2,
            1
    );

    // Print out the drink type and price
    System.out.println(drink1.getType());
    System.out.println("Total cost: $" + drink1.price());

    System.out.println("=========================================");

    /*
     * Create a Tea drink with 0 milk and 2 sugars.
     */
    Drink drink2 = machine.craftDrink(
            "Green Tea",
            "tea",
            0,
            2
    );

    // Print out the drink type and price
    System.out.println(drink2.getType());
    System.out.println("Total cost: $" + drink2.price());
  }
}
