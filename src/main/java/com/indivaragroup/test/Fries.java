package com.indivaragroup.test;

import java.math.BigDecimal;

class Fries extends Food {
    private String subCategory; // BAKWAN, TOFU (TAHU)

    public Fries(String subCategory) {
        super(subCategory, "FRIED FOOD");
        this.subCategory = subCategory.toUpperCase();
        calculatePrice();
    }

    private void calculatePrice() {
        if (subCategory.equalsIgnoreCase("BAKWAN")) {
            this.price = new BigDecimal("2000");
        } else if (subCategory.equalsIgnoreCase("TOFU") || subCategory.equalsIgnoreCase("TAHU")) {
            this.price = new BigDecimal("2500");
        }
    }

//    @Override
//    public void displayAllMenu() {
//        System.out.println("[ CATEGORY: FOOD - " + mainCategory + " ]");
//        System.out.println("Menu Name        : " + itemName);
//        System.out.println("Sub-Category     : " + subCategory);
//        System.out.println("Price            : Rp " + formatPrice(price));
//    }
}
