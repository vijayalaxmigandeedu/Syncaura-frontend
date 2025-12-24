package practiceprograms;
import java.util.Scanner;
public class Pattern3 {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print("Enter the number");
	int n=Sc.nextInt();
	int c=1;
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=n;j++) {
			if(i%2==1)
			System.out.print(c+++ " ");
			else
				System.out.print(--c+ " ");
			}System.out.println();
	}
	
	
}
}
