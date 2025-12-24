package recursionprograms;
import java.util.Scanner;
public class Squareofeachdigit {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.print("Enter the number: ");
		int n=Sc.nextInt();
		while(n!=0) {
			int digit=n%10;
		System.out.println(digit*digit);
		n/=10;
	}
	}
}
