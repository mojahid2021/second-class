package org.example;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String[] numbers = {"Name", "Phone"};

        for (int i = 0; i < numbers.length; i++){
            System.out.println(numbers[i]);
        }
        Employee emp1 = new Employee();
        Employee emp2 = new Employee();
        Department dept1 = new Department();
        dept1.setName("OOP1");
        dept1.setPhone("83747");
        System.out.println(dept1.getName());
        System.out.println(dept1.getPhone());

        emp1.printDetails("Md Mojahid", "017000000", "CSE", 10);
        emp1.printSalary(100);
    }
}
