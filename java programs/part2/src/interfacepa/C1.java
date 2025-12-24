package interfacepa;

public  class C1  implements I3{


	public void sleep() {
		System.out.println("Sleep in java class ");
		
	}
public class c extends C1 implements I{

	
	public void run() {
		System.out.println("daily run atleast 10 min ");
		
	}

	
	public void walk() {
		System.out.println("daily walk atleast 20 min ");
		
	}

	
	public void read() {
		System.out.println("daily read atleast 10 min ");
		
		}
	public void sleep() {
		System.out.println("sleep in java class ");
	}
	
}
public static void main(String[] args) {
	c obj = new c ();
}
	
}
