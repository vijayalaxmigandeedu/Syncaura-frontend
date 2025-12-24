package Numberpracticeprograms;

import java.util.Scanner;
public class Noofdigits {
	public static void main(String[] args) {
		System.out.print("Enter the number");
		Scanner Sc=new Scanner(System.in);
		int n=Sc.nextInt();
		n=421;
		while(n!=0) {
			int rem=n%10;
			System.out.println(rem);
			n/=10;
			
		}
		
	}
	}


