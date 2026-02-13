/**
 * Name: ANAS SALLAM
 * Course: CS-665 Software Designs & Patterns
 * Date: 02/12/2026
 * File Name: TestMachine.java
 * Description: This class is responsible for testing the Drink Machine.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.controllers.Machine;
import edu.bu.met.cs665.models.Drink;
import edu.bu.met.cs665.services.Milk;
import edu.bu.met.cs665.services.Sugar;
import org.junit.Test;
import edu.bu.met.cs665.models.Coffee;
import edu.bu.met.cs665.models.Tea;
import static org.junit.Assert.*;

/**
 * Unit tests for Drink Machine.
 */
public class TestMachine {

    public TestMachine() {
    }

    /*
     * Test 1: Test the base cost of a coffee drink.
     */
    @Test
    public void testCoffeeBaseCost() {

        Drink coffee = new Coffee("Espresso");
        assertEquals(2.00, coffee.price(), 0.001);
    }

    /*
     * Test 2: Test the base cost of a tea drink.
     */
    @Test
    public void testTeaBaseCost() {

        Drink tea = new Tea("Green Tea");
        assertEquals(1.50, tea.price(), 0.001);
    }


    /*
     * Test 3: Test the cost of a coffee drink with two milks.
     */
    @Test
    public void testMilkDecoratorCost() {

        Drink coffee = new Coffee("Americano");
        coffee = new Milk(coffee, 2);

        // 2.00 + (2 * 0.50) = 3.00
        assertEquals(3.00, coffee.price(), 0.001);
    }

    /*
     * Test 4: Test the cost of a tea drink with three sugars.
     */
    @Test
    public void testSugarDecoratorCost() {

        Drink tea = new Tea("Black Tea");
        tea = new Sugar(tea, 3);

        // 1.50 + (3 * 0.50) = 3.00
        assertEquals(3.00, tea.price(), 0.001);
    }

    /*
     * Test 5: Test the cost of a coffee drink with one milk and two sguars.
     */
    @Test
    public void testMilkAndSugarCombined() {

        Drink coffee = new Coffee("Latte Macchiato");
        coffee = new Milk(coffee, 1);
        coffee = new Sugar(coffee, 2);

        // 2.00 + 0.50 + 1.00 = 3.50
        assertEquals(3.50, coffee.price(), 0.001);
    }

    /*
     * Test 6: Test the description of a coffee drink with milk and sugar.
     */
    @Test
    public void testGetDescriptionWithDecorators() {

        Drink coffee = new Coffee("Espresso");
        coffee = new Milk(coffee, 1);
        coffee = new Sugar(coffee, 1);

        assertEquals("Espresso + Milk (1) + Sugar (1)",
                coffee.getType());
    }

    /*
     * Test 7: Test the validation of condiments (Valid case).
     */
    @Test
    public void testValidateCondimentsValidCase() {

        Machine machine = new Machine();
        assertTrue(machine.validateCondiments(2, 3));
    }

    /*
     * Test 8: Test the validation of condiments (Invalid case).
     */
    @Test
    public void testValidateCondimentsInvalidCase() {

        Machine machine = new Machine();
        assertFalse(machine.validateCondiments(4, 1));
    }

    /*
     * Test 9: Test the creation of a beverage machine.
     */
    @Test
    public void testBeverageMachineCreation() {

        Machine machine = new Machine();

        Drink drink = machine.craftDrink(
                "Espresso",
                "coffee",
                2,
                1
        );

        // 2.00 + 1.00 + 0.50 = 3.50
        assertEquals(3.50, drink.price(), 0.001);
    }
}

