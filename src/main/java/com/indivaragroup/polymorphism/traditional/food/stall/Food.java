package com.indivaragroup.polymorphism.traditional.food.stall;

import com.indivaragroup.polymorphism.traditional.food.stall.dto.MenuDTO;

public abstract class Food extends MenuDTO {
    public Food(String name, double basePrice) {
        super(name, basePrice);
    }
}