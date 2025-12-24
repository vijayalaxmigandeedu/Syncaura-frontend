package Numberpracticeprograms;
import java.util.Scanner;
public class Countofdigits {
public static void main(String[] args) {
	System.out.print("Enter the number");
	Scanner Sc=new Scanner(System.in);
	int n=Sc.nextInt();
	int c=0;
	while(n!=0) {
		n=n/10;
		c++ ;
	}
	System.out.println(c);
}
}
