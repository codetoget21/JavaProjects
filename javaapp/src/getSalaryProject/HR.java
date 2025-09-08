package getSalaryProject;

public class HR extends Employee{
	
	int salary;
	
	public HR(int salary) {
		this.salary = salary;
		printSalary();	
	}
	
	@Override
	public void printSalary() {
		this.salary = salary;
		int Actual_salary = salary - (salary*20)/100;//or salary*0.2
		System.out.println(Actual_salary);
		
	}
	

}
