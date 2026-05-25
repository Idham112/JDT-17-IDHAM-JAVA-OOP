package com.indivaragroup.inheritance.exam.company.role;

import com.indivaragroup.inheritance.exam.company.employee.Employee;
import com.indivaragroup.interfacing.EmployeeInterface;

public class Roles extends Employee implements EmployeeInterface {
    String position;

    @Override
    public String getPosition() {
        return position;
    }

    @Override
    public void employeePosition() {
        if (this.getAge() > 55) {
            this.position = "PENSIUN";
        } else if (this.getAge() >= 20 && this.getAge() <= 25) {
            this.position = "JUNIOR";
        } else if (this.getAge() > 25 && this.getAge() <= 35) {
            this.position = "MIDDLE TO SENIOR";
        }
    }
}
