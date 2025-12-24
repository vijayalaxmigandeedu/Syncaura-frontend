package methods;
import java.util.Scanner;
public class Rectangleparascannernoreturn {
          void area(int length, int breadth) {
	        int area = length * breadth;
	        System.out.println("Area of Rectangle: " + area);
	    }

	    void perimeter(int length, int breadth) {
	        int peri = 2 * (length + breadth);
	        System.out.println("Perimeter of Rectangle: " + peri);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Rectangleparascannernoreturn r = new Rectangleparascannernoreturn();

	        System.out.print("Enter length: ");
	        int l = sc.nextInt();
	        System.out.print("Enter breadth: ");
	        int b = sc.nextInt();
	        r.area(l, b);
	        r.perimeter(l, b);
	    }
	}


