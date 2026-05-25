package com.indivaragroup.polymorphism.traditional.food.stall;

/*
    1.  SAYA PUNYA WARUNG TEGAL DISINI SAYA HARUS MENAMPILKAN
        * MENU MAKANAN - INI MINIMAL 5 LAUK MAKANAN AJA INI KALO BISA ADA KATEGORI NYA JUGA
            - DAGING
                                           - GORENGAN
          SUB KATEGORI
            - IKAN
            - AYAM
            - SAPI                         - BAKWAN
                                           - TAHU
          SUB ANEKA KATEGORI NYA
            - GORENG
            - REBUS
        * MENU MINUMAN - INI ADA KATEGORI NYA DINGIN / PANAS / MANIS / KURANG MANIS / TAWAR
            1. 1 - 3 ANEKA MINUMAN - 1 - 5 KATEGORI MINUMANNYA
    2.  DARI MENU MAKANAN SAYA HARUS INFO HARGA NYA JUGA BERDASARKAN SUB KATEGORI & SUB ANEKA KATEGORI NYA

    NB: BUAT KAN CLASS DENGAN METODE POLYMORPHISM
 */

import com.indivaragroup.interfacing.traditional.food.stall.StallInterface;
import com.indivaragroup.polymorphism.traditional.food.stall.dto.MenuDTO;

import java.util.ArrayList;

public class TegalFoodStall implements StallInterface {

    // Deklarasi ArrayList berdasarkan DTO
    private ArrayList<MenuDTO> foodList;
    private ArrayList<MenuDTO> drinkList;

    public TegalFoodStall() {
        foodList = new ArrayList<>();
        drinkList = new ArrayList<>();
    }

    @Override
    public void addFood(Food food) {
        foodList.add(food);
    }

    @Override
    public void addDrink(Drink drink) {
        drinkList.add(drink);
    }

    @Override
    public void displayAllMenu() {
        System.out.println("==================================");
        System.out.println("       MENU WARUNG TEGAL OOP      ");
        System.out.println("==================================");

        System.out.println("\n[DAFTAR MAKANAN]");

        for (MenuDTO food : foodList) {
            food.displayInfo();
        }

        System.out.println("\n[DAFTAR MINUMAN]");

        for (MenuDTO drink : drinkList) {
            drink.displayInfo();
        }
        System.out.println("==================================");
    }
}