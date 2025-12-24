package recursionprograms;
import java.util.Scanner;
public class Firstdigprime {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.println("Enter the number: ");
	int n=Sc.nextInt();
	while(n>9) {
		n/=10;
		}
	if(isPrime(n))
		System.out.println("is prime");
	else
		System.out.println("not power");
	}
 public static boolean isPrime(int n) {
	 for(int i=2;i<=n/2;i++) {
		 if(n%i==0)
			 return false;
	 }
	 return true;
	
}

}
