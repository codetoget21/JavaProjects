package javaapp;

public class Stringobj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String s = "irise";
//		s = s.toUpperCase();
//		System.out.println(s);

//		String s = "irise";
//		System.out.println(s);
//		System.out.println(System.identityHashCode(s));
//		
//		String s1 = s.toUpperCase();
//		System.out.println(s1);
//		System.out.println(System.identityHashCode(s1));
//		
//		String s2 = s1.toLowerCase();
//		System.out.println(s2);
//		System.out.println(System.identityHashCode(s2));
//		
//		System.out.println(s==s2);//check memory address
//		System.out.println(s.equals(s2));//check contain 
		
		String x = "data";
		System.out.println(System.identityHashCode(x));
		String y = "data";
		System.out.println(System.identityHashCode(y));
		System.out.println(x==y);//same data so assign to same add in scp
		System.out.println(x.equals(y));//check contain only
		
		
		String z = new String("data");//new object created using new kw although same data value used
		System.out.println(System.identityHashCode(z));
		System.out.println(x==z);//same data but different object created 
		System.out.println(x.equals(z));//check contain only
		
	}

}
