package com.indivaragroup.test;

class Food extends TegalFoodStall {
    protected String mainCategory; // MEAT or FRIED FOOD

    public Food(String itemName, String mainCategory) {
        super(itemName);
        this.mainCategory = mainCategory;
    }
}
