package com.indivaragroup.inheritance.exam.company;

import com.indivaragroup.interfacing.company.OrganizationInterface;

import java.util.ArrayList;

/*
        1.  BUATKAN SAYA STRUKTUR ORGANISASI DIDALAM SEUBAH PERUSAHAAN
            PT. JDT 17 MAJU SEJAHTERA MANDIRI
            * MELIPUTI KARYAWAN LENGKAP DENGAN NAMA, UMUR, GAJI, POSISI
        2.  SECARA STRUKTUR ORGANISASI NYA KARYAWAN HARUS DIGOLONGKAN BERDASARKAN
            UMUR NYA EG: KALO UMURNYA MASIH MUDA 20 - 25 _ INI POSISI JUNIOR
            25 - 35 _ INI POSISI MIDDLE TO SENIOR
        3.  SECARA LEVEL DAN STRUKTUR ORGANISASI HARUS BISA MENTARGETKAN JUGA GAJI NYA
            BERDASARKAN LEVEL / POSISI, TAMBAHAN KALAU ADA KARYAWAN DIATAS UMUR 55.
            BILANG POSISI HEAD HRD SURUH PENSIUN
        4.  BUAT KAN CLASS INHERITANCE / EXTENDS DAN OBJECT NYA DARI POINT 1,2 DAN 3
        NP: NAMA ATTRIBUTE, TIPE DATA HARUS BENAR ya
            1.  KALO DUIT ( BIG DECIMAL ) kalo diprint bentuknya gaji 10,000,000
            2.  NAMA ORANG DIBUAT UPPERCASE ini bisa make (Object).toUpperCase()

         */

public class Organization implements OrganizationInterface {

    protected ArrayList<Employee> employees = new ArrayList<>();

    protected Management managementHrd = new Management();

    @Override
    public void addEmployee(Employee employee) {
        employees.add(employee);

        if (employee.getAge() > 55) {
            managementHrd.notifyHRD(employee);
        }
    }

    @Override
    public void showAllEmployees() {
        System.out.println("==================================================");
        System.out.println("   DATA KARYAWAN PT JDT 17 MAJU SEJAHTERA MANDIRI ");
        System.out.println("==================================================");
        if(employees.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
        }
        for (Employee emp : employees) {
            emp.showInfo();
            System.out.println("--------------------------------------------------");
        }
    }
}

