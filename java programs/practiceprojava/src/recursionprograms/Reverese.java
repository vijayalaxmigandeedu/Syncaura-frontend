package recursionprograms;
import java.util.Scanner;
public class Reverese {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print("Enter the number:");
	int n=123;
	int rev=0;
	while(n!=0) {
		int rem=n%10;
		rev=rev*10+rem;
		n/=10;
		}
	System.out.print(rev);
	
}
}
