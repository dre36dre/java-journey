package objectorientedprogramming;

public class Design extends Employee{

	public Design(String name, double salary, CharSequence hireDate) {
		super(name, salary, hireDate);
	}

	@Override
	public double calculateBonus() {
		return getSalary() * 0.15;
	}
	
	

}
