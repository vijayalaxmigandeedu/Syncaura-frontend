package methods;
import java.util.Scanner;

public class caliculaternonparascannernoreturn {
         Scanner sc = new Scanner(System.in);

	    public void add() {
	        System.out.print("Enter two numbers for addition: ");
	        int a = sc.nextInt(), b = sc.nextInt();
	        System.out.println("Addition: " + (a + b));
	    }

	    public void subtract() {
	        System.out.print("Enter two numbers for subtraction: ");
	        int a = sc.nextInt(), b = sc.nextInt();
	        System.out.println("Subtraction: " + (a - b));
	    }

	    public void multiply() {
	        System.out.print("Enter two numbers for multiplication: ");
	        int a = sc.nextInt(), b = sc.nextInt();
	        System.out.println("Multiplication: " + (a * b));
	    }

	    public void divide() {
	        System.out.print("Enter two numbers for division: ");
	        int a = sc.nextInt(), b = sc.nextInt();
	        System.out.println("Division: " + (a / b));
	    }

	    public void modulus() {
	        System.out.print("Enter two numbers for modulus: ");
	        int a = sc.nextInt(), b = sc.nextInt();
	        System.out.println("Modulus: " + (a % b));
	    }

	    public static void main(String[] args) {
	    	caliculaternonparascannernoreturn c = new caliculaternonparascannernoreturn();
	        c.add();
	        c.subtract();
	        c.multiply();
	        c.divide();
	        c.modulus();
	    }
	}


