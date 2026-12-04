package objectorientedprogramming;

public class Architect extends Employee{

	public Architect(String name, double salary, CharSequence hireDate) {
		super(name, salary, hireDate);
	}

	@Override
	public double calculateBonus() {
		return getSalary() * 0.30;
	}

}
