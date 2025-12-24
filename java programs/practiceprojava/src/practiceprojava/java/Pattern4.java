package practiceprojava.java;
import java.util.Scanner;
public class Pattern4 {
	public static void main(String[] args) {
		System.out.println("Enter the number: ");
		Scanner Sc=new Scanner(System.in);
		int n=Sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n;j++)
			{
				if(i==j || i+j==6) 
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("  ");
				}
			}
				
			System.out.println();
		}
		
	}
}

