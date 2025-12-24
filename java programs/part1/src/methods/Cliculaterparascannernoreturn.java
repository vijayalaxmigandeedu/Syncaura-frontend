package methods;
import java.util.Scanner;
public class Cliculaterparascannernoreturn {
	    void area() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter radius of circle: ");
	        double r = sc.nextDouble();
	        double area = 3.14 * r * r;
	        System.out.println("Area of Circle: " + area);
	    }

	    void perimeter() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter radius of circle: ");
	        double r = sc.nextDouble();
	        double perimeter = 2 * 3.14 * r;
	        System.out.println("Perimeter of Circle: " + perimeter);
	    }

	    public static void main(String[] args) {
	    	Cliculaterparascannernoreturn c = new Cliculaterparascannernoreturn();
	        c.area();
	        c.perimeter();
	    }
	}


