package com.indivaragroup.test;

import java.math.BigDecimal;

class Meat extends Food {
    private String subCategory;    // FISH, CHICKEN, BEEF
    private String cookingMethod;  // FRIED, BOILED

    public Meat(String subCategory, String cookingMethod) {
        // Construct item name combination automatically
        super(cookingMethod + " " + subCategory, "MEAT");
        this.subCategory = subCategory.toUpperCase();
        this.cookingMethod = cookingMethod.toUpperCase();
        calculatePrice();
    }

    private void calculatePrice() {
        // Target price based on sub-category and cooking method
        if (subCategory.equalsIgnoreCase("BEEF")) {
            this.price = cookingMethod.equalsIgnoreCase("FRIED") ? new BigDecimal("25000") : new BigDecimal("24000");
        } else if (subCategory.equalsIgnoreCase("CHICKEN")) {
            this.price = cookingMethod.equalsIgnoreCase("FRIED") ? new BigDecimal("18000") : new BigDecimal("16500");
        } else if (subCategory.equalsIgnoreCase("FISH")) {
            this.price = cookingMethod.equalsIgnoreCase("FRIED") ? new BigDecimal("15000") : new BigDecimal("14000");
        }
    }

//    @Override
//    public void displayAllMenu() {
//        System.out.println("[ CATEGORY: FOOD - " + mainCategory + " ]");
//        System.out.println("Menu Name        : " + itemName);
//        System.out.println("Sub-Category     : " + subCategory);
//        System.out.println("Cooking Method   : " + cookingMethod);
//        System.out.println("Price            : Rp " + formatPrice(price));
//    }
}