package objectorientedprogramming;

public class Dressmaker extends Employee {

	public Dressmaker(String name, double salary, CharSequence hireDate) {
		super(name, salary, hireDate);
	}

	@Override
	public double calculateBonus() {
		return getSalary()  *0.10;
	}

}
