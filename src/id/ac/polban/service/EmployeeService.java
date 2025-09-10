package id.ac.polban.service;

import id.ac.polban.model.Employee;

public class EmployeeService {
    // Dependency terhadap Employee
    public void printEmployee(Employee emp) {
        System.out.println("ID: " + emp.getId() +
                           ", Name: " + emp.getName() +
                           ", Department: " + emp.getDepartment().getName() +
                           ", Type: " + emp.getType());
    }
}
