package decision;

public class trianglepara {
public static void area(double b,double h) {
	double area=0.5 * b * h;
	System.out.println("area:"+area);
	}
public static void parameter(double a,double b,double c) {
	 double parameter=a+b+c;
	System.out.println("parameter:" + parameter);
}
public static void main(String[] args) {
	double a=10;
	double b=20;
	double c=30;
	double h=40;
	area(20,40);
	parameter(10,20,30);
	}
}
