package recursionprograms;
import java.util.Scanner;
public class Strongnum {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print("Enter the number:");
		 int n=Sc.nextInt();
	if(Strong(n))
		System.out.println("strong");
	else
		System.out.println("not strong");
		}
		public static boolean Strong(int n) {
			int temp=n;
			int sum=0;
			while(temp!=0) {
				int digit=temp%10;
				sum+=findfactorial(digit);
				temp/=10;
			}
			return sum==n;
		}
		public static int findfactorial(int digit) {
			int fact=1;
			for(int i=digit;i>=1;i++) {
				fact*=i;
			}
			return fact;
		}
}
