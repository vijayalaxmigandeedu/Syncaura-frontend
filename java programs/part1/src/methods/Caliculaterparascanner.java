package methods;
import java.util.Scanner;
public class Caliculaterparascanner {
	    
	      public int add(int a, int b) {
	        return a + b;
	    }

	   
	    public int subtract(int a, int b) {
	        return a - b;
	    }

	   
	    public int multiply(int a, int b) {
	        return a * b;
	    }

	    
	    public int divide(int a, int b) {
	        return a / b;   
	    }

	    public int modulus(int a, int b) {
	        return a % b;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        Caliculaterparascanner calc = new Caliculaterparascanner();

	        System.out.print("Enter first number: ");
	        int num1 = sc.nextInt();
	        System.out.print("Enter second number: ");
	        int num2 = sc.nextInt();

	        System.out.println("Addition: " + calc.add(num1, num2));
	        System.out.println("Subtraction: " + calc.subtract(num1, num2));
	        System.out.println("Multiplication: " + calc.multiply(num1, num2));
	        System.out.println("Division: " + calc.divide(num1, num2));
	        System.out.println("Modulus: " + calc.modulus(num1, num2));
	    }
	}


