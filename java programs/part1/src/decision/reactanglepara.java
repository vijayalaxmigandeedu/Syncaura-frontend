package decision;

public class reactanglepara {
public static void area(double l, double b) {
	System.out.println("area:"+l*b);
	}
public static void parameter(double l,double b) {
	System.out.println("parameter:"+ 2*(l+b));
	}

public static void main(String[] args) {
	double l=10;
	double b=20;
	area(10,20);
	parameter(10,20);
	
	}
	
}
