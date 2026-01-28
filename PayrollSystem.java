public class PayrollSystem {

    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee(1, "Amit", 45000);
        Employee e2 = new PartTimeEmployee(2, "Neha", 60, 400);

        Employee[] employees = {e1, e2};

        System.out.println("---- Payroll Details ----");

        for (Employee emp : employees) {
            emp.showDetails();
            System.out.println("Salary: ₹" + emp.calculateSalary());
            System.out.println();
        }
    }
}
class PartTimeEmployee extends Employee {

    int hours;
    double rate;

    PartTimeEmployee(int id, String name, int hours, double rate) {
        super(id, name);
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    double calculateSalary() {
        return hours * rate;
    }
}
class FullTimeEmployee extends Employee {

    double salary;

    FullTimeEmployee(int id, String name, double salary) {
        super(id, name);   // calling parent constructor
        this.salary = salary;
    }

    @Override
    double calculateSalary() {
        return salary;
    }
}
class Employee {

    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Salary will be calculated differently for each employee type
    double calculateSalary() {
        return 0;
    }

    void showDetails() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}
