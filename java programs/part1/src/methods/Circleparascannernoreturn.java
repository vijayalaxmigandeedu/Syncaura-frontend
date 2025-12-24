package methods;
import java.util.Scanner;
public class Circleparascannernoreturn {
        void area(double radius) {
	        double area = Math.PI * radius * radius;
	        System.out.println("Area of Circle: " + area);
	    }

	    void perimeter(double radius) {
	        double peri = 2 * Math.PI * radius;
	        System.out.println("Perimeter of Circle: " + peri);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Circleparascannernoreturn c = new Circleparascannernoreturn();

	        System.out.print("Enter radius: ");
	        double r = sc.nextDouble();
	        c.area(r);
	        c.perimeter(r);
	    }
	}


