package com.indivaragroup.polymorphism.traditional.food.stall;

import com.indivaragroup.polymorphism.traditional.food.stall.dto.MenuDTO;

public class Drink extends MenuDTO {
    private String temperature; // "Dingin", "Panas"
    private String sweetnessLevel; // "Manis", "Sedikit Manis", "Tawar"

    public Drink(String name, double basePrice, String temperature, String sweetnessLevel) {
        super(name, basePrice);
        this.temperature = temperature;
        this.sweetnessLevel = sweetnessLevel;
    }

    @Override
    public double calculateFinalPrice() {
        double finalPrice = this.basePrice;

        // es
        if (temperature.equalsIgnoreCase("Dingin")) finalPrice += 2000;

        // gula
        if (sweetnessLevel.equalsIgnoreCase("Manis")) finalPrice += 1500;
        else if (sweetnessLevel.equalsIgnoreCase("Sedikit Manis")) finalPrice += 500;

        return finalPrice;
    }

    @Override
    public void displayInfo() {
        System.out.println("- Minuman: " + name + " (" + temperature + ", " + sweetnessLevel + ") | Harga: Rp" + calculateFinalPrice());
    }
}
