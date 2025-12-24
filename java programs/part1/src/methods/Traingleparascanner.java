package methods;

import java.util.Scanner;

public class Traingleparascanner {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter base of traingle");
	System.out.println("Enter height of traingle");
	System.out.println("Enter side a:");
	System.out.println("Enter side b:");
	System.out.println("Enter side c:");
	double base=sc.nextDouble();
	double height=sc.nextDouble();
	double a=sc.nextDouble();
	double b=sc.nextDouble();
	double c=sc.nextDouble();
	double area=area(base,height);
	double parameter=parameter(a,b,c);
	System.out.println("Area :"+area);
	System.out.println("parameter:"+parameter);
	}
public static double area (double b,double h) {
	return 0.5*b*h;
}
public static double parameter(double a,double b,double c) {
	return a+b+c;
}
}
