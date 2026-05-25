package com.indivaragroup.polymorphism.traditional.food.stall.food;

import com.indivaragroup.polymorphism.traditional.food.stall.Food;

import java.math.BigDecimal;

public class FriedSnack extends Food {
    private String snackCategory; // "Bakwan", "Tahu"

    public FriedSnack(String name, double basePrice, String snackCategory) {
        super(name, basePrice);
        this.snackCategory = snackCategory;
    }

    @Override
    public double calculateFinalPrice() {
        double finalPrice = this.basePrice;

        if (snackCategory.equalsIgnoreCase("Bakwan")) finalPrice += 1500;
        else if (snackCategory.equalsIgnoreCase("Tahu")) finalPrice += 2000;

        return finalPrice;
    }

    @Override
    public void displayInfo() {
        System.out.println("- Lauk Gorengan: " + name + " (" + snackCategory + ") | Harga: Rp" + calculateFinalPrice());
    }
}
