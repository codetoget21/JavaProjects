package getSalaryProject;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee profile");
		
		String empRole = sc.next();
		
		Employee e;
		 
		 if(empRole.equalsIgnoreCase("HR")) {
			System.out.println("Enter HR Salary");
			int salary = sc.nextInt();
			 e = new HR(salary);	 
		 }
		 else {
			System.out.println("Enter Manager Salary");
			int salary = sc.nextInt();
			e = new Manager(salary);
		 }

	}

}
