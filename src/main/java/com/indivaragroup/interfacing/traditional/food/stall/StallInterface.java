package com.indivaragroup.interfacing.traditional.food.stall;

import com.indivaragroup.polymorphism.traditional.food.stall.Drink;
import com.indivaragroup.polymorphism.traditional.food.stall.Food;

public interface StallInterface {
    void addFood(Food food);
    void addDrink(Drink drink);
    void displayAllMenu();
}
