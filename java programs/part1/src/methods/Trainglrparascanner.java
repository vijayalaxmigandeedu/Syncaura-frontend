package methods;
import java.util.Scanner;
public class Trainglrparascanner {
	    public static double area(int base, int height) {
	        return 0.5 * base * height;
	    }

	    public static int perimeter(int a, int b, int c) {
	        return a + b + c;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter base: ");
	        int base = sc.nextInt();
	        System.out.print("Enter height: ");
	        int height = sc.nextInt();

	        System.out.println("Area of Triangle: " + area(base, height));

	        System.out.print("Enter 3 sides for perimeter: ");
	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        int c = sc.nextInt();

	        System.out.println("Perimeter of Triangle: " + perimeter(a, b, c));
	    }
	}


