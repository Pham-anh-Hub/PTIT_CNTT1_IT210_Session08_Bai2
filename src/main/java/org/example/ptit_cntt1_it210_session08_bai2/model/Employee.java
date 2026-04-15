package org.example.ptit_cntt1_it210_session08_bai2.model;

public class Employee {
    private Long eId;
    private String eName;
    private int age;
    private String department;
    private Double salary;

    public Employee() {
    }

    public Employee(Long eId, String eName, int age, String department, Double salary) {
        this.eId = eId;
        this.eName = eName;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public Long geteId() {
        return eId;
    }

    public void seteId(Long eId) {
        this.eId = eId;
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
