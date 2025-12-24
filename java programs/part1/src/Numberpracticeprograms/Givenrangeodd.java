package Numberpracticeprograms;
import java.util.Scanner;
public class Givenrangeodd {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print(" enter starting range:");
	int s=Sc.nextInt();
	System.out.println(" Enter ending range");
	int e=Sc.nextInt();
	for(int i=s;i<=e;i++) {
		if(isodd(i))
			System.out.println(i);
		
	}
		
	}
	public static boolean isodd(int n) {
		if(n%2!=0)
			return true;
			else
				return false;
	}
	
}

