package decision;

public class Trianglenonparareturn {
public static double area() {
	double b=20;
	double h=40;
	System.out.println(0.5*b*h);
	return(0.5*b*h);
	}
public static double perimeter() {
	double a=10;
	double b=20;
	double c=30;
	System.out.println(a+b+c);
	return(a+b+c);
}
public static void main(String[] args) {
	area();
	perimeter();
	}
}
