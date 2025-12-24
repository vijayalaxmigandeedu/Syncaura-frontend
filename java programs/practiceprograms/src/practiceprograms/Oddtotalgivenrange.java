package practiceprograms;

import java.util.Scanner;
public class Oddtotalgivenrange {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.print("Enter start  number");
		int s=Sc.nextInt();
		System.out.print("Enter last number");
		int e=Sc.nextInt();
		int sum=0;
		for(int i=s;i<=e;i++) {
			if(i%2!=0);
			sum=sum+i;
			}
		System.out.print(sum);
	}

	}


