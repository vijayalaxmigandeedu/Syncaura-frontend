package methods;
import java.util.Scanner;
public class Rectanglenonparascanner {
            void area() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter length of rectangle: ");
	        double length = sc.nextDouble();
	        System.out.print("Enter breadth of rectangle: ");
	        double breadth = sc.nextDouble();
	        double area = length * breadth;
	        System.out.println("Area of Rectangle: " + area);
	    }

	    void perimeter() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter length of rectangle: ");
	        double length = sc.nextDouble();
	        System.out.print("Enter breadth of rectangle: ");
	        double breadth = sc.nextDouble();
	        double perimeter = 2 * (length + breadth);
	        System.out.println("Perimeter of Rectangle: " + perimeter);
	    }

	    public static void main(String[] args) {
	    	Rectanglenonparascanner r = new Rectanglenonparascanner();
	        r.area();
	        r.perimeter();
	    }
	}
