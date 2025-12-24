package methods;
import java.util.Scanner;
public class Caliculater {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);	
		int n1=sc.nextInt();
		char op=sc.next().charAt(0);
		int n2=sc.nextInt();
		switch(op) {
		case '+'->{
			System.out.println(n1+n2);
		}
		case '-'->{
			System.out.println(n1-n2);
		}
		case '*'->{
			System.out.println(n1*n2);
		}
		case '/'->{
			System.out.println(n1/n2);
		}
		case '%'->{
			System.out.println(n1%n2);
		}
		}
	}
}
