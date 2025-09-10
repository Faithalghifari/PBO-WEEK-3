package id.ac.polban;

import id.ac.polban.model.Department;
import id.ac.polban.model.Employee;
import id.ac.polban.model.EmploymentType;
import id.ac.polban.service.EmployeeService;

public class App {
    public static void main(String[] args) {
        // Buat department
        Department dept = new Department("IT", "Information Technology");

        // Buat employee
        Employee emp1 = new Employee("E001", "Alice", dept, EmploymentType.FULLTIME);
        Employee emp2 = new Employee("E002", "Bob", dept, EmploymentType.CONTRACT);

        // Service untuk mengelola employee
        EmployeeService service = new EmployeeService();
        service.printEmployee(emp1);
        service.printEmployee(emp2);

        // Contoh penggunaan static
        System.out.println("Total employees: " + Employee.getCounter());
    }
}
