

class Employee1 {
    // Instance variables
    int employeeId;
    String name;
    double salary;

    // Static variable to track the total number of employees
    static int employeeCount = 0;

    // Constructor to initialize instance variables
    public Employee1(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        
        // Increment employeeCount every time an object is created
        employeeCount++;
    }

    // Method to display individual employee details
    public void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println(); // Prints a blank line for clean spacing
    }

    // Static method to display the total number of employees
    public static void displayEmployeeCount() {
        System.out.println("Total Employees: " + employeeCount);
    }

// Main class to run the program

    public static void main(String[] args) {
        // Create three employee objects using Employee1
        Employee1 emp1 = new Employee1(101, "Alice", 50000.0);
        Employee1 emp2 = new Employee1(102, "Bob", 60000.0);
        Employee1 emp3 = new Employee1(103, "Charlie", 55000.0);

        // Display the details of each employee
        emp1.displayEmployee();
        emp2.displayEmployee();
        emp3.displayEmployee();

        // Display the total employee count
        Employee1.displayEmployeeCount();
    }
}