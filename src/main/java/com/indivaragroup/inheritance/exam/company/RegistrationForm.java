package com.indivaragroup.inheritance.exam.company;

import com.indivaragroup.exception.validation.employee.EmployeeValidation;
import com.indivaragroup.exception.validation.employee.EmployeeValidationException;

import java.util.Scanner;

public class RegistrationForm {
    public void showForm(Organization org) {
        Scanner scanner = new Scanner(System.in);
        boolean continueInput = true;

        while (continueInput) {
            System.out.println("\n=== FORM PENDAFTARAN KARYAWAN ===");
            Employee newEmp = new Employee();

            try {
                // INPUT DATA
                System.out.print("Masukkan Nama: ");
                newEmp.setName(scanner.nextLine());

                System.out.print("Masukkan Umur: ");
                newEmp.setAge(Integer.parseInt(scanner.nextLine()));

                System.out.print("Masukkan Role yang dilamar (cth: JAVA DEVELOPER): ");
                newEmp.setRole(scanner.nextLine());

                // VALIDASI MENGGUNAKAN REFLECTION
                EmployeeValidation.validate(newEmp);

                // JIKA LOLOS VALIDASI, MASUKKAN KE ORGANISASI
                org.addEmployee(newEmp);
                System.out.println("[+] PENDAFTARAN BERHASIL! DATA KARYAWAN DITAMBAHKAN.");

            } catch (NumberFormatException e) {
                System.out.println("[-] ERROR: Input umur harus menggunakan angka!");
            } catch (EmployeeValidationException e) {
                System.out.println("[-] VALIDATION ERROR: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[-] ERROR SISTEM: " + e.getMessage());
            }

            // PROMPT LOOPING
            System.out.print("\nApakah ingin mendaftarkan karyawan lain? (y/n): ");
            String ans = scanner.nextLine();
            if (ans.equalsIgnoreCase("n")) {
                continueInput = false;
            }
        }

        // Menampilkan rekapitulasi pada akhir sesi
        org.showAllEmployees();
    }
}
