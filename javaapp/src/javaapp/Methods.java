package javaapp;

public class Methods {

	public static void main(String[] args) {
		
		Methods obj = new Methods();
		obj.printName();
		obj.printAge(10);
		System.out.println(obj.printAddress());
		System.out.println(obj.printID(101));
		
		
		
		
	}
	
	//Mainly Type of methods--1. non-parameterized
	//                        2. parameterized
	
	//void non-parameterized method
	//void parameterized method
	//return non-parameetrized method
	//return parameterized method
	
	//1.void non-parameterized method
	
	public void printName() {
		System.out.println("Name");
	}
	
	//2.void parameterized method
	
	public void printAge(int age) {
		System.out.println(age);
	}
	
	//3.return non-parameetrized method
	
	public String printAddress() {
		return null;
	}
	
	//4.return parameterized method
	
	public int printID(int id) {
		return 0;
	}
	
	
	
	
	
	
	
	
	
	
		
		
		
	
	
	

}
