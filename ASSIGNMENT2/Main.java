package ASSIGNMENT2;

import java.util.Scanner;

// Base class
class Main {
    int id;
    String name;
    double salary;

    public Main() {
        id = 0;
        name = "";
        salary = 0.0;
    }

    public void accept(Scanner sc) {
        System.out.print("Enter Employee ID: ");
        id = sc.nextInt();
        sc.nextLine();  // consume newline
        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();
        System.out.print("Enter Employee Salary: ");
        salary = sc.nextDouble();
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

// Derived class
class Manager extends Main {
    private double bonus;

    public Manager() {
        super();
        bonus = 0.0;
    }

    @Override
    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter Manager Bonus: ");
        bonus = sc.nextDouble();
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary (Salary + Bonus): " + totalSalary());
    }

    public double totalSalary() {
        return salary + bonus;
    }
}

// Main class with main method
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of managers: ");
        int n = sc.nextInt();

        Manager[] managers = new Manager[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Manager " + (i + 1) + ":");
            managers[i] = new Manager();
            managers[i].accept(sc);
        }

        // Find manager with maximum total salary
        Manager maxManager = managers[0];
        for (int i = 1; i < n; i++) {
            if (managers[i].totalSalary() > maxManager.totalSalary()) {
                maxManager = managers[i];
            }
        }

        System.out.println("\nManager with maximum total salary:");
        maxManager.display();

        sc.close();
    }
}
