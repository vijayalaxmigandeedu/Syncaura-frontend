package methods;

import java.util.Scanner;
	    
void area(int base, int height) {
	        double area = 0.5 * base * height;
	        System.out.println("Area of Triangle: " + area);
	    }

	    void perimeter(int a, int b, int c) {
	        int peri = a + b + c;
	        System.out.println("Perimeter of Triangle: " + peri);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Traingleparascannernoreturn t = new Traingleparascannernoreturn();

	        System.out.print("Enter base: ");
	        int base = sc.nextInt();
	        System.out.print("Enter height: ");
	        int height = sc.nextInt();
	        t.area(base, height);

	        System.out.print("Enter side a: ");
	        int a = sc.nextInt();
	        System.out.print("Enter side b: ");
	        int b = sc.nextInt();
	        System.out.print("Enter side c: ");
	        int c = sc.nextInt();
	        t.perimeter(a, b, c);
	    }
	


