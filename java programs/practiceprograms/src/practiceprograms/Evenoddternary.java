package practiceprograms;

import java.util.Scanner;

public class Evenoddternary {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.print("Enter the number:");
		int n=Sc.nextInt();
		String res=n%2==0 ? "even" : "odd";
		System.out.println(n+ " is "+ res );
			
			
		}
		
	}

