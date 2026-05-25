package com.indivaragroup.inheritance.exam.company.employee;

import java.math.BigDecimal;

public class Employee {
    String name;
    private int age;
    BigDecimal salary;
    String role;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public String getRole() {
        return role;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public void setRole(String role) {
        this.role = role;
    }


}
