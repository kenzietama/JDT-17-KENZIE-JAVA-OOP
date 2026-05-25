package com.indivaragroup.polymorphism.traditional.food.stall.food;

import com.indivaragroup.polymorphism.traditional.food.stall.Food;

public class Meat extends Food {
    private String meatCategory; // "Ikan", "Ayam", "Sapi"
    private String cookingMethod; // "Goreng", "Rebus"

    public Meat(String name, double basePrice, String meatCategory, String cookingMethod) {
        super(name, basePrice);
        this.meatCategory = meatCategory;
        this.cookingMethod = cookingMethod;
    }

    @Override
    public double calculateFinalPrice() {
        double finalPrice = this.basePrice;

        // sub kategori
        if (meatCategory.equalsIgnoreCase("Sapi")) finalPrice += 15000;
        else if (meatCategory.equalsIgnoreCase("Ayam")) finalPrice += 10000;
        else if (meatCategory.equalsIgnoreCase("Ikan")) finalPrice += 8000;

        // varian
        if (cookingMethod.equalsIgnoreCase("Goreng")) finalPrice += 2000;

        return finalPrice;
    }

    @Override
    public void displayInfo() {
        System.out.println("- Lauk Daging: " + name + " (" + meatCategory + " " + cookingMethod + ") | Harga: Rp" + calculateFinalPrice());
    }
}
