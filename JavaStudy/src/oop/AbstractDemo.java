package oop;

abstract class Employee {
    private final String name;

    Employee(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    private final double monthlySalary;

    FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

public class AbstractDemo {
    public static void main(String[] args) {
        Employee employee = new FullTimeEmployee("李四", 8000);
        System.out.println(employee.getName() + " 的工资：" + employee.calculateSalary());
    }
}
