package practiceprograms;
import java.util.Scanner;

public class Evenoddpractice {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print("Enter the number:");
	int n=Sc.nextInt();
	if(n%2==0) 
		System.out.print(" the number is even ");
		else
			System.out.println(" the number is odd ");
	}
	
}

