package com.indivaragroup.inheritance.exam.company;

class Management extends Employee {

    // Method khusus role management / HRD
    public void notifyHRD(Employee employee) {
        System.out.println("\n[NOTIFIKASI HEAD HRD]");
        System.out.println("Karyawan bernama " + employee.getName() +
                " sudah berumur " + employee.getAge() + " tahun. Pensiunkan!");
        System.out.println("==================================================\n");
    }
}
