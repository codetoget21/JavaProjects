package javaapp;

public class Constructor {

	public static void main(String[] args) {
		
		Constructor obj = new Constructor();
		
	}
	
//	static{
//		System.out.println("In Static Block");//static keyword executes without creating obj of class
//	}
	
	
	//default Constructor
	public Constructor() {
		System.out.println("In default Constructor");//Constructor name as class name without any return type & executes code when class obj is created
	}
	
//	//Parameterized Constructor
//	public Constructor(int n) {
//		System.out.println("In Parameterized Constructor");//parameterized Constructor called over default Constructor
//	}
	
	
	
	

}
