package methods;
import java.util.Scanner;
public class Rectanglenonparascannernoreturn {
	    void area() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter length: ");
	        double l = sc.nextDouble();
	        System.out.print("Enter breadth: ");
	        double b = sc.nextDouble();

	        double area = l * b;
	        System.out.println("Area of Rectangle: " + area);
	    }

	    void perimeter() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter length: ");
	        double l = sc.nextDouble();
	        System.out.print("Enter breadth: ");
	        double b = sc.nextDouble();

	        double perimeter = 2 * (l + b);
	        System.out.println("Perimeter of Rectangle: " + perimeter);
	    }

	    public static void main(String[] args) {
	    	Rectanglenonparascannernoreturn r = new Rectanglenonparascannernoreturn();
	        r.area();
	        r.perimeter();
	    }
	}


