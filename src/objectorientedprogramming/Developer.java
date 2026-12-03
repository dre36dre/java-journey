package objectorientedprogramming;

public class Developer extends Employee {

	public Developer(String name, double salary, CharSequence hireDate) {
		super(name, salary, hireDate);
	}

	@Override
	public double calculateBonus() {
		return getSalary() * 0.15;
	}

}
