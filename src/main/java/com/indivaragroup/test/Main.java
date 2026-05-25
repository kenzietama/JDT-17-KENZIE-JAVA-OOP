package com.indivaragroup.test;

public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        WARUNG TEGAL FOOD STALL MENU     ");
        System.out.println("=========================================\n");

        // Polymorphism in action: Array of parent class holding various child objects
        TegalFoodStall[] wartegMenu = new TegalFoodStall[8];

        // 5 Required Food Items (Covering Meat & Fried Food categories)
        wartegMenu[0] = new Meat("CHICKEN", "FRIED");
        wartegMenu[1] = new Meat("FISH", "BOILED");
        wartegMenu[2] = new Meat("BEEF", "FRIED");
        wartegMenu[3] = new Fries("BAKWAN");
        wartegMenu[4] = new Fries("TAHU");

        // Drink Items (Covering Hot/Cold & Sweetness attributes)
        wartegMenu[5] = new Drink("TEA", "COLD", "SWEET");
        wartegMenu[6] = new Drink("COFFEE", "HOT", "LESS SWEET");
        wartegMenu[7] = new Drink("MILK", "COLD", "PLAIN");

        // Executing polymorphism: loop through all items using the SAME method name
        for (TegalFoodStall item : wartegMenu) {
            item.displayAllMenu();
            System.out.println("-----------------------------------------");
        }
    }
}