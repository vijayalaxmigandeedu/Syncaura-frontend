package practiceprograms;

import java.util.Scanner;

public class Pattern24 {
	public static void main(String[] args){
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=Sc.nextInt();
		for(int i=1;i<=n;i++){
		    for( int j=1;j<=2*n-1;j++){
		        if(i+j<=n-1&&i+j<=2*n-1)
		        System.out.print(" * ");
		        else
		        System.out.print("   ");
		    }System.out.println();
		}
		    }
		}



