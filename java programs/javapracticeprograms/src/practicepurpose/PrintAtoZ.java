package practicepurpose;
import java.util.Scanner;
public class PrintAtoZ {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Enter the  starting charecter:");
	char s=sc.next().charAt(0);
	
	
	System.out.println("Enter the ending charecter");
	char e=sc.next().charAt(0);
	
	for(int i=s;i<=e;i++) {
		
		System.out.println((char)i+"---->"+i);
	}
}
}
