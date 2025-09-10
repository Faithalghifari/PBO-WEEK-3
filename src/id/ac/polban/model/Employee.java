package id.ac.polban.model;

public class Employee {
    private String id;
    private String name;
    private Department department; // Aggregation
    private EmploymentType type;

    // static counter
    private static int counter = 0;

    public Employee(String id, String name, Department department, EmploymentType type) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.type = type;
        counter++;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public EmploymentType getType() {
        return type;
    }

    // Static method
    public static int getCounter() {
        return counter;
    }
}
