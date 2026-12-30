import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }

    double calculateSalary() {
        return salary;
    }
}

class Developer extends Employee {
    Developer(int i, String n, double s) {
        super(i, n, s);
    }

    double calculateSalary() {
        return salary + salary * 0.20;
    }
}

class Manager extends Employee {
    Manager(int i, String n, double s) {
        super(i, n, s);
    }

    double calculateSalary() {
        return salary + salary * 0.40;
    }
}

public class Employee15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        int id = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();
        double salary = sc.nextDouble();

        Employee e;

        if (type.equalsIgnoreCase("Developer"))
            e = new Developer(id, name, salary);
        else
            e = new Manager(id, name, salary);

        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + type);
        System.out.println("Total Salary: " + e.calculateSalary());
    }
}
