package com.indivaragroup.exception.validation.employee;

import com.indivaragroup.inheritance.exam.company.Employee;

import java.lang.reflect.Field;

public class EmployeeValidation {
    public static void validate(Employee employee) throws IllegalAccessException, EmployeeValidationException {
        Field[] fields = employee.getClass().getDeclaredFields();

        String name = "";
        int age = 0;
        String role = "";

        for (Field field : fields) {
            field.setAccessible(true);
            String fieldName = field.getName();
            Object value = field.get(employee);

            // Validasi Nama
            if (fieldName.equals("name")) {
                if (value == null || ((String) value).trim().isEmpty()) {
                    throw new EmployeeValidationException("NAMA TIDAK BOLEH KOSONG!");
                }
                name = (String) value;
                if (name.length() < 5) {
                    throw new EmployeeValidationException("MINIMAL NAMA ADALAH 5 KARAKTER!");
                }
            }

            // Validasi Umur
            if (fieldName.equals("age")) {
                age = (int) value;
                if (age < 20) {
                    throw new EmployeeValidationException("UMUR TIDAK BOLEH DI BAWAH 20 TAHUN!");
                }
                if (age > 35) {
                    throw new EmployeeValidationException("UMUR TIDAK BOLEH LEBIH DARI 35 TAHUN!");
                }
            }

            // Validasi Role
            if (fieldName.equals("role")) {
                if (value == null || ((String) value).trim().isEmpty()) {
                    throw new EmployeeValidationException("ROLE YANG DILAMAR TIDAK BOLEH KOSONG!");
                }
                role = (String) value;
            }
        }

        // Validasi Spesifik Role (Cross-field Validation)
        if (role.equalsIgnoreCase("JAVA DEVELOPER") && age < 20) {
            throw new EmployeeValidationException("ROLE JAVA DEVELOPER TIDAK BOLEH DI BAWAH 20 TAHUN!");
        }
    }
}
