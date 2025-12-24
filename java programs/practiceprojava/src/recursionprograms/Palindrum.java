package recursionprograms;
import java.util.Scanner;
public class Palindrum {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print("Enter the number: ");
	int n=121;
	int rev=0;
	int temp=n;
	while(n!=0) {
		int rem=n%10;
		rev=rev*10+rem;
		n/=10;
		}
	if(rev==temp) {
		System.out.print("palindrum");
		}
	else
		System.out.print("not palindrum");
	}
}
