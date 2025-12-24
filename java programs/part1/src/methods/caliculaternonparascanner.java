package methods;
import java.util.Scanner;
public class caliculaternonparascanner {
	    Scanner sc = new Scanner(System.in);
	    public int add() {
	        System.out.print("Enter two numbers for addition: ");
	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        return a + b;
	    }
	    public int subtract() {
	        System.out.print("Enter two numbers for subtraction: ");
	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        return a - b;
	    }

	    public int multiply() {
	        System.out.print("Enter two numbers for multiplication: ");
	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        return a * b;
	    }

	    public int divide() {
	        System.out.print("Enter two numbers for division: ");
	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        return a / b;  
	    }

	    public int modulus() {
	        System.out.print("Enter two numbers for modulus: ");
	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        return a % b;
	    }

	    public static void main(String[] args) {
	    	caliculaternonparascanner calc = new caliculaternonparascanner();
            System.out.println("Addition: " + calc.add());
	        System.out.println("Subtraction: " + calc.subtract());
	        System.out.println("Multiplication: " + calc.multiply());
	        System.out.println("Division: " + calc.divide());
	        System.out.println("Modulus: " + calc.modulus());
	    }
	}


