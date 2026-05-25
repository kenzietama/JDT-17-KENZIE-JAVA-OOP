package com.indivaragroup;

import com.indivaragroup.inheritance.exam.company.Employee;
import com.indivaragroup.inheritance.exam.company.Organization;
import com.indivaragroup.inheritance.exam.company.RegistrationForm;
import com.indivaragroup.polymorphism.traditional.food.stall.Drink;
import com.indivaragroup.polymorphism.traditional.food.stall.TegalFoodStall;
import com.indivaragroup.polymorphism.traditional.food.stall.food.FriedSnack;
import com.indivaragroup.polymorphism.traditional.food.stall.food.Meat;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Organization ptJDT = new Organization();
//
//        Employee employee1 = new Employee();
//        employee1.setName("budi doremi");
//        employee1.setAge(23);
//        ptJDT.addEmployee(employee1);
//
//        Employee employee2 = new Employee();
//        employee2.setName("andi saputra");
//        employee2.setAge(30);
//        ptJDT.addEmployee(employee2);
//
//        Employee employee3 = new Employee();
//        employee3.setName("joko widodo");
//        employee3.setAge(58);
//        ptJDT.addEmployee(employee3);
//
//        ptJDT.showAllEmployees();

        RegistrationForm form = new RegistrationForm();
        form.showForm(ptJDT);

        TegalFoodStall warteg = new TegalFoodStall();

        warteg.addFood(new Meat("Ikan Lele", 5000, "Ikan", "Goreng"));
        warteg.addFood(new Meat("Ayam Kampung", 5000, "Ayam", "Rebus"));
        warteg.addFood(new Meat("Rendang", 5000, "Sapi", "Rebus"));

        warteg.addFood(new FriedSnack("Bakwan Sayur Jagung", 0, "Bakwan"));
        warteg.addFood(new FriedSnack("Tahu Isi Pedas", 0, "Tahu"));

        warteg.addDrink(new Drink("Kopi", 3000, "Dingin", "Manis"));
        warteg.addDrink(new Drink("Teh", 3000, "Panas", "Tawar"));
        warteg.addDrink(new Drink("Es Jeruk", 4000, "Dingin", "Sedikit Manis"));

        warteg.displayAllMenu();
    }
}