package objectorientedprogramming;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
public class EmployeeRepository {

    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Employee findByName(String name) {

     return employees.stream()
    		 .filter(employee -> employee.getName()
    		 .equalsIgnoreCase(name))
    		 .findFirst()
    		 .orElse(null);
    }
    
    public List<Employee> findEmployeesWithSalaryGreaterThan(
            double salary) {

        return employees.stream()
                .filter(employee ->
                        employee.getSalary() > salary)
                .collect(Collectors.toList());
    }
    
    public Employee findHighestSalary() {
    	return employees.stream()
    			.max(Comparator.comparing(Employee::getSalary))
    			.orElse(null);
    }
    
    public Employee findLowestSalary() {
    	return employees.stream()
    			.min(Comparator.comparing(Employee::getSalary))
    			.orElse(null);
    }
    
    
    
    public double totalPayroll() {
    	return employees.stream()
    			.mapToDouble(Employee::getSalary)
    			.sum();
    }
    
    
    
    public double averageSalary() {
    	return employees.stream()
    			.mapToDouble(Employee:: getSalary)
    			.average()
    			.orElse(0);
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
    
    public Optional<Employee> findEmployeeByName(String name){
       	return employees.stream()
       			.filter(employee -> employee.getName().equalsIgnoreCase(name))
       			.findFirst();
       }
	
    public Optional<Employee>  findBySalary(double salary){
    	return employees.stream()
    			.filter(employee -> employee.getSalary()==salary  )
    			.findFirst();
    }
    
    public Optional<Employee> findByYearsOfService(long years) {
        return employees.stream()
                .filter(employee -> employee.getYearsOfService() == years)
                .findFirst();
    }
    
    
    public Optional<Employee> findOldestEmployee(){
    	return employees.stream()
    			.min(Comparator.comparing(Employee::getHireDate));
    			
    }
    
    public Optional<Employee>  findMostRecentEmployee(){
    	return employees.stream()
    			.max(Comparator.comparing(Employee::getHireDate));
    }
    
    
    
    
    
}