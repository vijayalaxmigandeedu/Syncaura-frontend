package methods;
import java.util.Scanner;
public class Circlenonparascannernoreturn {
             void add() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter first number: ");
	        int a = sc.nextInt();
	        System.out.print("Enter second number: ");
	        int b = sc.nextInt();
	        int sum = a + b;
	        System.out.println("Addition: " + sum);
	    }

	    void subtract() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter first number: ");
	        int a = sc.nextInt();
	        System.out.print("Enter second number: ");
	        int b = sc.nextInt();
	        int sub = a - b;
	        System.out.println("Subtraction: " + sub);
	    }

	    void multiply() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter first number: ");
	        int a = sc.nextInt();
	        System.out.print("Enter second number: ");
	        int b = sc.nextInt();
	        int mul = a * b;
	        System.out.println("Multiplication: " + mul);
	    }

	    void divide() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter first number: ");
	        int a = sc.nextInt();
	        System.out.print("Enter second number: ");
	        int b = sc.nextInt();
	        if (b != 0) {
	            int div = a / b;
	            System.out.println("Division: " + div);
	        } else {
	            System.out.println("Cannot divide by zero!");
	        }
	    }

	    public static void main(String[] args) {
	    	Circlenonparascannernoreturn c = new   Circlenonparascannernoreturn();
	        c.add();
	        c.subtract();
	        c.multiply();
	        c.divide();
	    }
	}

