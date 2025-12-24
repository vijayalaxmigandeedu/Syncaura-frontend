package practiceprograms;
import java.util.Scanner;
public class Pattern6 {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print("Enter the number:");
	int n=Sc.nextInt();
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=n;j++) {
			if(i==1||j==n||i==j) 
				System.out.print("* ");
				else
					System.out.print("  ");
			}System.out.println();
				
		}
	}
}

