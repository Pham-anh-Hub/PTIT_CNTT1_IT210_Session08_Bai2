package org.example.ptit_cntt1_it210_session08_bai2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeDTO {

    @NotNull(message = "Name can't be null")
    @NotBlank(message = "Department can't be null")
    private String eName;

    @NotNull(message = "Age can't be null")
    @Min(value = 18, message = "Age is not valid")
    private int age;

    @NotNull(message = "Department can't be null")
    @NotBlank(message = "Department can't be null")
    private String department;

    @NotNull(message = "Salary can't be null")
    @Min(value = 0, message = "Salary is not Valid")
    private Double salary;

    public EmployeeDTO() {
    }

    public EmployeeDTO(String eName, int age, String department, Double salary) {
        this.eName = eName;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
