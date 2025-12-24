package methods;
import java.util.Scanner;
public class Squareparascannernoreturn {
           void area(int side) {
	        int area = side * side;
	        System.out.println("Area of Square: " + area);
	    }

	    void perimeter(int side) {
	        int peri = 4 * side;
	        System.out.println("Perimeter of Square: " + peri);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Squareparascannernoreturn s = new Squareparascannernoreturn();

	        System.out.print("Enter side: ");
	        int side = sc.nextInt();
	        s.area(side);
	        s.perimeter(side);
	    }
	}


