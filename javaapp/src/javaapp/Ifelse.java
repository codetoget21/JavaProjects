package javaapp;

import java.util.Scanner;


public class Ifelse {
	
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number which you want to check : ");
		int a = sc.nextInt();
		
		if(a%2==0) {
			System.out.println("Given number "+a+" is Even");
			}
		
			
		else {
			System.out.println("Given number "+a+" is odd");
			}
	}
}
