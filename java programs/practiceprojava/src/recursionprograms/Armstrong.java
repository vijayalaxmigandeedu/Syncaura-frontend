package recursionprograms;
import java.util.Scanner;
public class Armstrong {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print("Enter the number:");
	int n=Sc.nextInt();
	if(isArmstrong(n))
		System.out.println("Armstrong number");
	else
		System.out.println("Not Armstrong number");
	}
public static boolean isArmstrong(int n) {
	int temp=n;
	int sum=0;
	while(temp!=0) {
		int digit=temp%10;
		sum+=power(digit,countofdigits(n));
		temp/=10;
	}
	return sum==n;
}
public static int countofdigits(int n) {
	int count=0;
	while(n!=0) {
		n/=10;
		count++;
		}
	return count;
}
public static int power(int n,int p) {
	int pow=1;
	for(int i=1;i<=p;i++) {
		pow*=n;
	}
	return pow;
			
}
}
