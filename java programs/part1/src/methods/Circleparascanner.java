package methods;
import java.util.Scanner;
public class Circleparascanner {
	    public static double area(int radius) {
	        return Math.PI * radius * radius;
	    }

	    public static double perimeter(int radius) {
	        return 2 * Math.PI * radius;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter radius: ");
	        int radius = sc.nextInt();

	        System.out.println("Area of Circle: " + area(radius));
	        System.out.println("Perimeter of Circle: " + perimeter(radius));
	    }
	}


