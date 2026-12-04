package objectorientedprogramming;

public class Engineer extends Employee{

	public Engineer(String name, double salary, CharSequence hireDate) {
		super(name, salary, hireDate);
	}

	@Override
	public double calculateBonus() {
		return getSalary() * 0.25;
	}

}
