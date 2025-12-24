package practiceprograms;
import java.util.Scanner;
public class ForaskeyAtoZ {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the position:");
	int n=sc.nextInt();
	System.out.println((char)(64+n));
}
}
