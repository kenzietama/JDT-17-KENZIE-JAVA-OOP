package com.indivaragroup.test;

import java.math.BigDecimal;

public class TegalFoodStall {
    protected String itemName;
    protected BigDecimal price;

    public TegalFoodStall(String itemName) {
        this.itemName = itemName.toUpperCase();
        this.price = BigDecimal.ZERO;
    }

    // Polymorphic method to be overridden by subclasses
    public void displayAllMenu() {
        System.out.println("General Menu Item: " + itemName);
    }
}
