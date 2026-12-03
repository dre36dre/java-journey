package objectorientedprogramming;

public class Manager extends Employee {

	public Manager(String name, double salary, CharSequence hireDate) {
		super(name, salary, hireDate);
	}

	@Override
	public double calculateBonus() {

		return getSalary() *0.25 ;
	}

}
