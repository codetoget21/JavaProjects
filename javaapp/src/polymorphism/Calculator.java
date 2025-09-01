package polymorphism;
//polymorphism has 2 types: 1)OVERLOADING 2)OVER-RIDING
public class Calculator {
	
	//constructor overloading//default constructor is only one 
	public Calculator() {
		
	}
	
	public Calculator(int a) {
			
		}
	
	public Calculator(int a, int b) {
		
	}
	
	//method overloading // data type sequence should be different//compile time polymorphism
	//access modifier wont matter in overloading
	protected void addition() {
		System.out.println("addition");
	}
	
	public void addition(int x, int y) {
			System.out.println(x+y);
	}
	
	//return type wont matter in overloading
	public int addition(int x, int y, int z) {
		System.out.println(x+y+z);
		return x+y+z ;
		
	}
	
	//Example 2: // data type sequence should be different
	public void display(int id, String name) {
		System.out.println("ID = "+id+" & Name: "+name);
	}
	public void display(String name, int id) {
		System.out.println("Name: "+name+" & ID = "+id);	
	}


}
