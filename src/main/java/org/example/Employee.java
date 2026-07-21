package org.example;

public class Employee {
    private String name;
    private String phone;
    private String department;
    private double salary;

//    public Employee(String name, String phone, String department, double salary) {
//        this.name = name;
//        this.phone = phone;
//        this.department = department;
//        this.salary = salary;
//    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void printDetails(String name, String phone, String department, double salary){
        System.out.println("User Information");
        System.out.println("Name :" + name + ", Phone :" + phone +", Department :" + department);
    }

    public void printSalary(double salary){
        System.out.println("Salary Information");
        System.out.println("Salary :" + salary);
    }
}
