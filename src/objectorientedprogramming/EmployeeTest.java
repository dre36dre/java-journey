package objectorientedprogramming;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeTest {
public static void main(String[] args) {
	
	
	List<Employee> employees=new ArrayList<>();
	
	
	employees.add(new Manager("Anderson", 50000, "20/03/1995"));
	employees.add(new Dressmaker("Linda", 5000, "01/04/1995"));
	
	employees.add(new Architect("Hugo", 10000, "25/11/2024"));
	
	employees.add(new Design("Maria", 5000, "25/01/2025"));
	
	employees.add(new Engineer("Pedro", 2000, "26/09/2026"));
	employees.add(new Developer("Paul", 2000, "26/09/2026"));
	
	
	employees.sort(Comparator.comparing(Employee::getName));
	
	//Employee emp= employees.get(5);
	//employees.remove(emp);
	
	for(Employee employee: employees) {
		System.out.println("Name: " +employee.getName());
		System.out.println("Salary: "+employee.getSalary());
		System.out.println("Years of service: "+employee.getYearsOfService());
		System.out.println("Final Salary: " +employee.calculateFinalSalary());
		System.out.println("==================================================");
		
		
	}
	System.out.println("Employees: "+employees.size());
	Employee firstEmployee=employees.get(0);
	System.out.println("First employee: "+firstEmployee.getName());
		
		Employee secondEmployee=employees.get(1);
		System.out.println("Second employee: "+secondEmployee.getName());
		
	if(employees.isEmpty()) {
		System.out.println("Employee not found");
	}else {
		System.out.println("List exist ");
	}
	

}
}
