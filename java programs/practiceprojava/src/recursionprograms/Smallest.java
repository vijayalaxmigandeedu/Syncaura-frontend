package recursionprograms;
import java.util.Scanner;
public class Smallest {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	
	int n=2543;
	int small=Integer.MAX_VALUE;
	while(n!=10) {
		int digit=n%10;
		if(digit<small)
			small=digit;
		n/=10;
		}
      System.out.print(small);
}
	
}
