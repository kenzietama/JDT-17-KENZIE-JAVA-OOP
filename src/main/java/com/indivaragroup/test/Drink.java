package com.indivaragroup.test;

import java.math.BigDecimal;

class Drink extends TegalFoodStall {
    private String temperature; // HOT, COLD
    private String sweetness;   // SWEET, LESS SWEET, PLAIN

    public Drink(String itemName, String temperature, String sweetness) {
        super(itemName);
        this.temperature = temperature.toUpperCase();
        this.sweetness = sweetness.toUpperCase();
        calculatePrice();
    }

    private void calculatePrice() {
        BigDecimal basePrice = new BigDecimal("3000"); // Default for Tea

        if (itemName.equalsIgnoreCase("COFFEE")) {
            basePrice = new BigDecimal("5000");
        } else if (itemName.equalsIgnoreCase("MILK")) {
            basePrice = new BigDecimal("7000");
        }

        // Add extra 1,000 IDR if the drink is cold
        if (temperature.equalsIgnoreCase("COLD")) {
            basePrice = basePrice.add(new BigDecimal("1000"));
        }
        this.price = basePrice;
    }

//    @Override
//    public void displayAllMenu() {
//        System.out.println("[ CATEGORY: DRINK ]");
//        System.out.println("Menu Name        : " + itemName);
//        System.out.println("Temperature      : " + temperature);
//        System.out.println("Sweetness Level  : " + sweetness);
//        System.out.println("Price            : Rp " + formatPrice(price));
//    }
}
