package recursionprograms;
import java.util.Scanner;
public class Primesum {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	int s=Sc.nextInt();
	System.out.println("Enter starting number: ");
	int e=Sc.nextInt();
	System.out.println("Enter ending number: ");
	int sum=0;
	for(int i=s;i<=e;i++) {
		if(Primesum(1)) {
			sum+=i;
			}
		}
	System.out.println(sum);
}
public static boolean Primesum(int n) {
	int c=0;
	for(int i=2;i<=n/2;i++) {
		if(n%i==0);{
		c++;
		break;
		}
		}
	if(c==0)
		return true;
	else
		return false;
}
}

