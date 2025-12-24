package recursionprograms;
import java.util.Scanner;
public class Swap2num {
public static void main(String[] args) {
	Scanner Sc=new Scanner(System.in);
	System.out.println("Enter the 2 numbers: ");
	int n1=Sc.nextInt();
	int n2=Sc.nextInt();
	System.out.println("n1:"+n1);
	System.out.println("n2:"+n2);
	int temp=n1;
	n1=n2;
	n2=temp;
	System.out.println("n1 :"+n1);
	System.out.println("n2:"+n2);
	

}
}
