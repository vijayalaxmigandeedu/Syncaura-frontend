package recursionprograms;
import java.util.Scanner;
public class Automarfic {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.println("Enter the number:");
	int n=Sc.nextInt();
	int sq=n*n;	
	if(isAutomarfic(n,sq))
		System.out.println("Automorfic number");
	else
		System.out.println("Not automorfic number");
	}
	public static boolean isAutomarfic(int n,int sq) {
		while(n!=0) {
			if(n%10 !=sq%10)
				return false;
			n/=10;
			sq/=10;
		}
		return true;
	
		
	}
}

