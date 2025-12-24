package methods;
import java.util.Scanner;
public class Rectangleparascanner {
	    public static int area(int length, int breadth) {
	        return length * breadth;
	    }

	    public static int perimeter(int length, int breadth) {
	        return 2 * (length + breadth);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter length: ");
	        int length = sc.nextInt();
	        System.out.print("Enter breadth: ");
	        int breadth = sc.nextInt();

	        System.out.println("Area of Rectangle: " + area(length, breadth));
	        System.out.println("Perimeter of Rectangle: " + perimeter(length, breadth));
	    }
	}


