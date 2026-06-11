public class Employee {
    // 1. Encapsulation: Private fields
    private int id;
    private String name;
    private String department;
    private double salary; // Assuming monthly salary

    // Constructor to initialize fields
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // 2. Encapsulation: Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }


    // 3. Core Method: Calculate standard annual salary
    public double calculateAnnualSalary() {
        return this.salary * 12;
    }

    // 4. Method Overloading: Same method name, different parameters (adds a bonus)
    public double calculateAnnualSalary(double bonus) {
        return (this.salary * 12) + bonus;
    }

    // 3. Core Method: Display employee details
    public void displayDetails() {
        System.out.println("--- Employee Details ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Monthly Salary: $" + salary);
        System.out.println("Annual Salary: $" + calculateAnnualSalary());
    }

    // 5. Override toString() method
    @Override
    public String toString() {
        return "Employee [ID=" + id + ", Name=" + name + ", Department=" + department + ", Monthly Salary=$" + salary + "]";
    }
}
class Main {
    public static void main(String[] args) {
        // Creating an employee object
        Employee emp = new Employee(101, "Alice Smith", "Engineering", 5000.0);

        // Testing toString() override
        System.out.println(emp); 

        System.out.println();

        // Testing Method Overloading
        System.out.println("Base Annual Salary: $" + emp.calculateAnnualSalary());
        System.out.println("Annual Salary with $2500 Bonus: $" + emp.calculateAnnualSalary(2500.0));

        System.out.println();

        // Testing displayDetails method
        emp.displayDetails();
    }
}