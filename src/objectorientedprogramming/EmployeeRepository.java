package objectorientedprogramming;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeRepository {

    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Employee findByName(String name) {

        for (Employee employee : employees) {

            if (employee.getName().equalsIgnoreCase(name)) {
                return employee;
            }
        }

        return null;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public int countEmployees() {
        return employees.size();
    }
    
    
    public void sortBySalaryDescending() {
    	employees.sort(Comparator.comparing(Employee::getSalary).reversed());
    }
    
    public void sortByNameDescending() {
    	employees.sort(Comparator.comparing(Employee::getName).reversed());
    }
    
    public void sortByServiceDescending() {
    	employees.sort(Comparator.comparing(Employee::getYearsOfService).reversed());
    }
    
    
    
}