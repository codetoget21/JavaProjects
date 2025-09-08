package getSalaryProject;

public class Manager extends Employee{
	
	public Manager (int salary) {
		int Actual_salary = salary - (salary*10)/100;//or salary*0.1
		System.out.println(Actual_salary);
			
	}
	
	@Override
	public void printSalary() {

	}

}
