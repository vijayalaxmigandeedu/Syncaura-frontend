package methods;
import java.util.Scanner;
public class Trainglenonparascanner{
	    public static double area(int base, int height) {
	        return 0.5 * base * height;
	    }

	    public static int perimeter(int a, int b, int c) {
	        return a + b + c;
	    }
public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter base of Triangle: ");
	        int base = sc.nextInt();
	        System.out.print("Enter height of Triangle: ");
	        int height = sc.nextInt();
	        System.out.print("Enter side1: ");
	        int a = sc.nextInt();
	        System.out.print("Enter side2: ");
	        int b = sc.nextInt();
	        System.out.print("Enter side3: ");
	        int c = sc.nextInt();

	        System.out.println("Area of Triangle = " + area(base, height));
	        System.out.println("Perimeter of Triangle = " + perimeter(a, b, c));
	    }
	}

