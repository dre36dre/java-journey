package objectorientedprogramming;

public class Intern extends Employee {

	public Intern(String name, double salary, CharSequence hireDate) {
		super(name, salary, hireDate);
	}

	@Override
	public double calculateBonus() {
		return getSalary() * 0.05;
	}

}
