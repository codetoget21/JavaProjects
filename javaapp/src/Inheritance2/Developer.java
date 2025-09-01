package Inheritance2;

public class Developer extends Employee {
	
	int age = 23;
	
	int empID = 110;
	
	public Developer() {
		System.out.println("Constructor-Developer");
		}
	
	public void printAge() {
		System.out.println(12);
	}
	@Override
	public void printCity() {
		System.out.println("Pune");
	}
	
	public void printProject() {
		System.out.println("Google");
	}
	

}
