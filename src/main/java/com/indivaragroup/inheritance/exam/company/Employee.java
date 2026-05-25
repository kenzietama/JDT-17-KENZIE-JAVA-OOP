package com.indivaragroup.inheritance.exam.company;

import java.math.BigDecimal;

public class Employee {
    protected String name;
    protected int age;
    protected String role; // Tambahan atribut untuk menampung Role
    protected BigDecimal salary;
    protected String position;

    public void setName(String name) { this.name = name != null ? name.toUpperCase() : null; }
    public String getName() { return this.name; }

    public void setAge(int age) {
        this.age = age;
        setPosisiDanGaji();
    }
    public int getAge() { return this.age; }

    public void setRole(String role) { this.role = role != null ? role.toUpperCase() : null; }
    public String getRole() { return this.role; }

    private void setPosisiDanGaji() {
        if (this.age >= 20 && this.age <= 25) {
            this.position = "JUNIOR";
            this.salary = new BigDecimal("5000000");
        } else if (this.age > 25 && this.age <= 35) {
            this.position = "MIDDLE TO SENIOR";
            this.salary = new BigDecimal("12000000");
        } else if (this.age > 55) {
            this.position = "MUST BE RETIRED";
            this.salary = new BigDecimal("20000000");
        } else {
            this.position = "UNDEFINED";
            this.salary = new BigDecimal("0");
        }
    }

    public void showInfo() {
        String formattedSalary = this.salary != null ? String.format("%,d", this.salary.longValue()) : "0";
        System.out.println("NAMA    : " + this.name);
        System.out.println("UMUR    : " + this.age + " TAHUN");
        System.out.println("ROLE    : " + this.role);
        System.out.println("POSISI  : " + this.position);
        System.out.println("GAJI    : Rp. " + formattedSalary);
    }
}
