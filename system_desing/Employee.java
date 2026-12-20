package system_desing;

/** Represents an employee with chained constructors. */
public class Employee {
    private String name;
    private double salary;

    /** Creates an employee with a name and default salary. */
    public Employee(String name) {
        this(name, 0.0);
    }

    /** Creates an employee with a name and salary. */
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    /** Prints employee information. */
    public void printInfo() {
        System.out.println("Employee{name='" + name + "', salary=" + salary + "}");
    }
}
