package objectorientedprogramming;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Funcionario {

	private String name;
	private double salary;
	private LocalDate hireDate;
	DateTimeFormatter dateTimeFormatter;
	
	
	long yearsOfService=ChronoUnit.YEARS.between(hireDate, LocalDate.now());
	
	
	public Funcionario(String name, double salary,CharSequence hireDate) {
		setName(name);
		setSalary(salary);
		this.hireDate=LocalDate.parse(hireDate,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	}

	public String getName() {
		return name;
	}
	
	public void setName(String name) {
	    if(name == null || name.isBlank()) {
	        throw new IllegalArgumentException("Name cannot be empty");
	    }
	    this.name = name;
	}



	public double getSalary() {
		return salary;
	}



	public void setSalary(double salary) {
		if(salary>0) {
			this.salary = salary;
		} else {
	        System.out.println("Salary must be greater than zero!");
	    }
	}


	public LocalDate getHireDate() {
		return hireDate;
	}

	public void setHireDate(LocalDate hireDate) {
		this.hireDate = hireDate;
	}


	
	public double calculateBonus(){
		if(yearsOfService>=5) {
			return salary *0.20;
	}
		return salary *0.10;
		
		}
	
	public double calculateTax() {
		return salary * 0.10;
	}
	
	public double newSalary() {
		if(yearsOfService>=5) {
			return salary *1.20;
		}else if(yearsOfService>=3) {
			return salary * 1.10;
		}
		return salary * 1.05;
	}
	
	public double calculateFinalSalary() {
		double adjustedSalary=newSalary();
		double bonus=calculateBonus();
		double tax=calculateTax();
		return adjustedSalary+bonus-tax;
	}
	
	
	
	
}
