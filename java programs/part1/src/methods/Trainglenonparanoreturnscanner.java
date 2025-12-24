package methods;
import java.util.Scanner;
public class Trainglenonparanoreturnscanner {
            void area() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter base: ");
	        double base = sc.nextDouble();
	        System.out.print("Enter height: ");
	        double height = sc.nextDouble();
	        double area = 0.5 * base * height;
	        System.out.println("Area of Triangle: " + area);
	    }

	    void perimeter() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter side1: ");
	        double s1 = sc.nextDouble();
	        System.out.print("Enter side2: ");
	        double s2 = sc.nextDouble();
	        System.out.print("Enter side3: ");
	        double s3 = sc.nextDouble();
	        double perimeter = s1 + s2 + s3;
	        System.out.println("Perimeter of Triangle: " + perimeter);
	    }

	    public static void main(String[] args) {
	    	Trainglenonparanoreturnscanner t=new Trainglenonparanoreturnscanner();
	        t.area();
	        t.perimeter();
	    }
	}

	   
