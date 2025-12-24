package practiceprograms;
import java.util.Scanner;
public class Pattern25 {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	for(int i=1;i<=7;i++) {
		for ( int j=1;j<=5;j++) {
			if(i<=5&&j==1||i-j==4&&j<=3||i-j==2&&j==4||i<=5&&j==5) 
				System.out.print(" * ");
				else
					System.out.print("   ");
			}System.out.println();
		}
	for(int i=1;i<=7;i++) {
		for(int j=1;j<=5;j++) {
			if(i==1||j==3||i==7)
				System.out.print(" * ");
			else
				System.out.print("   ");
				
		}System.out.println();
	}
	for(int i=1;i<=7;i++) {
		for(int j=1;j<=5;j++) {
			if(i==4||j==1||j==5)
				System.out.print(" * ");
			else
				System.out.print("   ");
		}
		System.out.println();
	}
}
}

