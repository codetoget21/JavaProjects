package javaapp;

public class Break {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 1;
		while(x<=10) {
			System.out.println(x);
			x++;
			if(x==5) {
				break;//break the loop iteration or exit or stop loop
			}
		}
	}
}
