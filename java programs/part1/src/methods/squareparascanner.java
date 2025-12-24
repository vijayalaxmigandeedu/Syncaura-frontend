package methods;
import java.util.Scanner;
public class squareparascanner {
	    public static int area(int side) {
	        return side * side;
	    }

	    public static int perimeter(int side) {
	        return 4 * side;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter side of square: ");
	        int side = sc.nextInt();

	        System.out.println("Area of Square: " + area(side));
	        System.out.println("Perimeter of Square: " + perimeter(side));
	    }
	}



	