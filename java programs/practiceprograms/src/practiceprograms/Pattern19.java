package practiceprograms;
import java.util.Scanner;
public class Pattern19 {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.print("Enter the number: ");
	int n=Sc.nextInt();
	for(int i=1;i<=2*n-1;i++) 
	for(int j=1;j<=2*n-1;j++){
		for(j=1;j<=n;j++) {
			if(i+j>=n+1 &&i +j<=3*n+1 && j-i<=n-1 && i-j<=n-1) 
				System.out.print("*");
				else
					System.out.print("  ");
			}
		}System.out.println();
	}
}

