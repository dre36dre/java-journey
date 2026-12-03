package objectorientedprogramming;

public class EmployeeTest {
public static void main(String[] args) {
	Employee manager=new Manager("Hugo", 10000, "25/11/2024");
	
	Employee developer=new Developer("Maria", 5000, "25/01/2025");
	
	Employee intern=new Intern("Pedro", 2000, "26/09/2026");
	
	System.out.println(manager.getName());
	
	System.out.println("Salary: " + manager.getSalary());
	System.out.println("Bonus: " + manager.calculateBonus());
	System.out.println("Tax: " + manager.calculateTax());
	System.out.println("Years: " +manager.getYearsOfService());
	System.out.println("Final: " + manager.calculateFinalSalary());
	
	System.out.println("\n"+developer.getName());
	
	System.out.println("Salary: " + developer.getSalary());
	System.out.println("Bonus: " + developer.calculateBonus());
	System.out.println("Tax: " + developer.calculateTax());
	System.out.println("Years: " + developer.getYearsOfService());
	System.out.println("Final: " + developer.calculateFinalSalary());
	
	System.out.println("\n"+intern.getName());
	
	System.out.println("Salary: " + intern.getSalary());
	System.out.println("Bonus: " + intern.calculateBonus());
	System.out.println("Tax: " + intern.calculateTax());
	System.out.println("Years: " + intern.getYearsOfService());
	System.out.println("Final: " + intern.calculateFinalSalary());
}
}
