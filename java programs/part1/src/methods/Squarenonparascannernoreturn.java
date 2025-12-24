package methods;
import java.util.Scanner;
public class Squarenonparascannernoreturn {
	    void area() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter side of square: ");
	        double side = sc.nextDouble();
	        double area = side * side;
	        System.out.println("Area of Square: " + area);
	    }

	    void perimeter() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter side of square: ");
	        double side = sc.nextDouble();
	        double perimeter = 4 * side;
	        System.out.println("Perimeter of Square: " + perimeter);
	    }

	    public static void main(String[] args) {
	    	Squarenonparascannernoreturn s = new Squarenonparascannernoreturn();
	        s.area();
	        s.perimeter();
	    }
	}
 	

