package polymorphism;

public class main {

	public static void main(String[] args) {
		
		Calculator c = new Calculator();
		c.addition();
		c.addition(2, 4);
		c.addition(1, 10, 10);
		c.display(101,"john");
		c.display("david",100);
		

	}

}
