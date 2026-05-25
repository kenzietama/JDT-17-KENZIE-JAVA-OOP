package com.indivaragroup.polymorphism.traditional.food.stall.dto;

public abstract class MenuDTO {
    protected String name;
    protected double basePrice;

    protected MenuDTO(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public abstract double calculateFinalPrice();
    public abstract void displayInfo();
}