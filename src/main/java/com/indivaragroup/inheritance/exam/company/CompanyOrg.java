package com.indivaragroup.inheritance.exam.company;

import com.indivaragroup.inheritance.exam.company.role.Roles;
import com.indivaragroup.exception.validation.employee.EmployeeException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

 /*
        1. Buatkan struktur organisasi didalam sebuah perusahaan PT JDT 17 Maju Sejahtera Mandiri
            * Meliputi karyawan lengkap dengan nama, umur, gaji, posisi

        2. Secara struktur organisasinya karyawan harus digolongkan berdasarkan
            umurnya
            * 20-25 ini posisi junior
            * 25-35 ini posisi middle to senior

        3. Secara level dan struktur organisasi harus bisa targetkan juga gajinya berdasarkan level/posisi
            Tambahan kalo ada karyawan diatas umur 55 bilang posisi head hrd suruh pensiun

        4. butkan class inheritance/extends dan objectnya dari point 1, 2, dan 3

        NP: nama attribute, tipe data harus benar
            1. kalo duit BIG DECIMAL, output 10,000,000
            2. nama orang dibuat UPPERCASE pake .toUpperCase()

        5. validasi untuk karyawan baru
            * Validasi name apabila kosong Minimal char adalah 5 char
            * validasi Umur tidak boleh dibawah 20, tidak boleh lebih dari 35
            * Validasi Umur apabila role yang dilamar java dev tidak boleh dibawa 20 tahun
            * Validasi role yang dilamar tidak boleh kosong

        NB: gunakan exception class
            gunakan class reflection juga
        */


public class CompanyOrg {
    public static void CompanyOrganization() {

        Scanner scan  = new Scanner(System.in);

        try {
            System.out.print("Enter Name: ");
            String name = scan.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(scan.nextLine());

            System.out.print("Enter Role: ");
            String role = scan.nextLine();

            // Validation using the messages defined in the Exception class
            if (name.length() < 5) {
                throw new EmployeeException(EmployeeException.MSG_NAME_SHORT);
            }
            if (age < 20 || age > 35) {
                throw new EmployeeException(EmployeeException.MSG_AGE_INVALID);
            }
            if (role.isEmpty()) {
                throw new EmployeeException(EmployeeException.MSG_ROLE_EMPTY);
            }
            if (role.equalsIgnoreCase("Java Dev") && age < 20) {
                throw new EmployeeException(EmployeeException.MSG_JAVA_DEV_AGE);
            }

            Roles employee = new Roles();
            employee.setName(name);
            employee.setAge(age);
            employee.setRole(role);
            System.out.println("Employee created!");

        } catch (EmployeeException e) {
            System.err.println("Error: " + e.getMessage());
        }

/*
        ArrayList<Roles> employeeList = new ArrayList<>();

        Roles employee1 = new Roles();
        employee1.setName("Danu");
        employee1.setAge(23);
        employee1.setSalary(new BigDecimal("6000000"));
        employee1.setRole("Java Developer");
        employee1.employeePosition();
        employeeList.add(employee1);

        Roles employee2 = new Roles();
        employee2.setName("Siti");
        employee2.setAge(30);
        employee2.setSalary(new BigDecimal("12000000"));
        employee2.setRole("HR");
        employee2.employeePosition();
        employeeList.add(employee2);

        Roles employee3 = new Roles();
        employee3.setName("Budi");
        employee3.setAge(60); // Contoh kasus pensiun
        employee3.setSalary(new BigDecimal("25000000"));
        employee3.setRole("Director");
        employee3.employeePosition();
        employeeList.add(employee3);

        for (Roles employee : employeeList) {
            System.out.println("Employee name: " + employee.getName());
            System.out.println("Employee age: " + employee.getAge());
            System.out.println("Salary: " + employee.getSalary());
            System.out.println("Role: " + employee.getRole());
            System.out.println("Position: " + employee.getPosition());
            System.out.println("=============================");
        }
*/
    }
}
