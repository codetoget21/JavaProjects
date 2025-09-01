package Inheritance2;

public class Main2 {

	public static void main(String[] args) {
	
//		Employee e = new Developer();//mtd search from child class //var search start from parent i.e. Tiger
//		System.out.println(e.empID);
//		System.out.println(e.name);
//		
//    	e.printCity();
//		e.printSalary();
		//e.printProject(); //this med not printed bz ref class is loaded & child class const loaded// for printing this mtd will be override in both class
		
		
//		Developer d = new Developer();
//		d.printVehicle();
//		d.printAge();
		
		Employee e = new Developer();
		e.printVehicle();
		e.printCity();
	
//		Developer.printVehicle();// static mtd call without obj
//		System.out.println(Developer.abc);//static var
			
	}

}
