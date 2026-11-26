package vezbe6;

public class Employee {
	
	protected String name;
	protected int baseSalary;

	
	public Employee() {
		super();
	}
	
	public Employee (String name, int baseSalary) {
	this.name = name;
	this.baseSalary = baseSalary;
	
	}
	
	public double calculateSalary() {
		return baseSalary - baseSalary*0.1 - baseSalary*0.2;
		
		
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(int baseSalary) {
		this.baseSalary = baseSalary;
	}
	
	
	
	
	
	
	

}
