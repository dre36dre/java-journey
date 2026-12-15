package objectorientedprogramming;

import java.util.List;

import jdk.internal.misc.FileSystemOption;


public class EmployeeTest {

    public static void main(String[] args) {
    	
    	System.out.println("TESTE MAX MIN");
    	System.out.println(System.getProperty("java.version"));
    	
    	
        EmployeeRepository repository =    new EmployeeRepository();
       
       
       
       
       repository.addEmployee( new Developer( "Gabriel",7000, "08/08/2008"));

        repository.addEmployee(new Manager("Anderson",50000, "20/03/1995"));

        repository.addEmployee(new Dressmaker("Linda", 5000, "01/04/1995"));

        repository.addEmployee(new Architect("Hugo", 10000,  "25/11/2024"));

        repository.addEmployee(new Design("Maria",  5000,"25/01/2025"));

        repository.addEmployee(new Engineer("Pedro", 2000,  "26/09/2026"));

        repository.addEmployee(new Developer("Paul", 2000,"26/09/2026"));
        System.out.println("Entrou no max/min");
        Employee highestSalary=repository.findHighestSalary();
        Employee lowestSalary=repository.findLowestSalary();
        System.out.println(highestSalary);
        System.out.println(lowestSalary);
        
        
        System.out.println("\n========Highest salary=============\n");
        System.out.println("Highest salary: "  +highestSalary.getName());
        System.out.println("Highest salary: "  +highestSalary.getSalary());
        System.out.println("\n========Lowest salary=============\n");
        System.out.println("Lowest salary: "  +lowestSalary.getName());
        System.out.println("Lowest salary: "  +lowestSalary.getSalary());          
        
        System.out.println("Total payroll: "+repository.totalPayroll());
        
        
        
        Employee found =    repository.findByName("Maria");

        if (found != null) {
            System.out.println(
                    found.getName() + " Found!");
        }

        for (Employee employee : repository.getEmployees()) {

            System.out.println( "Name: "   + employee.getName());

            System.out.println("Salary: " + employee.getSalary());

            System.out.println("Years of service: " + employee.getYearsOfService());

            System.out.println("Final Salary: "  + employee.calculateFinalSalary());

            System.out.println("================================");
        }

        System.out.println("Employees: " + repository.countEmployees());
        
        repository.sortBySalaryDescending();
        
        
        for(Employee employee: repository.getEmployees()) {
        	System.out.println("Name: "+employee.getName());
        	System.out.println("Salary: "+employee.getSalary());
        }
        
        System.out.println("=========Order by years de service==========");
        repository.sortByServiceDescending() ;
        
        for(Employee employee: repository.getEmployees()) {
        	
        	System.out.println("Name: "+employee.getName());
        	System.out.println("Service: "+employee.getYearsOfService());
        }
        
        List<Employee> result=repository.findEmployeesWithSalaryGreaterThan(5000);
        
        System.out.println("Salary greater than:"+result);
        
        System.out.println("Total payroll: "+repository.totalPayroll());
        
        System.out.println("Average salary: "+repository.averageSalary());
        
        System.out.println("\n===============Employee names==================");
        
        repository.getEmployees()
        			.stream()
        			.map(Employee::getName)
        			.forEach(System.out::println);
        
        System.out.println("\n====Employee names Uppercase====");
        
        repository.getEmployees()
        			.stream()
        			.map(employee -> employee.getName()
        			.toUpperCase())
        			.forEach(System.out::println);
        
        
        
        
        
    }
}