package recursionprograms;
import java.util.Scanner;
public class Npowerp {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print("Enter number:");
	int n=Sc.nextInt();
	System.out.print("Enter the power:");
	int p=Sc.nextInt();
	System.out.println(Math.pow(n,p));
}
public static int Npowerp(int n,int p) {
	int power=1;
	for(int i=1;i<=p;i++) {
		power=n;
	}
	return power;
}
}
