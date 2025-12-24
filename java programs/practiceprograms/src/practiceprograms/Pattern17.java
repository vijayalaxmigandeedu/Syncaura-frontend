package practiceprograms;

import java.util.Scanner;

public class Pattern17 {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.print("Enter the number:");
		int n=Sc.nextInt();
		for(int i=1;i<=n;i++) {
		for(int j=1;j<=2*n-1;j++) {
			if(i==1||i==j||i+j==2*n||i==1) 
				System.out.print("* ");
				else if(i==n/2+1&&j==n)
					System.out.print(" o  ");
			}
			System.out.println();
		}
		}
	}


