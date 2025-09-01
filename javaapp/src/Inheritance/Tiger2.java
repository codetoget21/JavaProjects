package Inheritance;

public class Tiger2 extends Animal2 {
	
	public Tiger2() {
		System.out.println("In Tiger Constructor - Child");
	}

	@Override
	public void printName() {
		System.out.println("Tiger");
	}

//	@Override
//	public void printAge() {
//		
//		System.out.println(12);
//	}

	
	public void printColour() {
		System.out.println("Yellow");
	}
	
	

}
