package recursionprograms;
import java.util.Scanner;
public class Swap2 {
//public static void main(String[] args) {
//Scanner Sc=new Scanner(System.in);
//System.out.println("Ennter the two numbers: ");
//int a=Sc.nextInt();
//int b=Sc.nextInt();
//System.out.println("a:"+a);
//System.out.println("b:"+b);
//a=a+b;
//b=a-b;
//a=a-b;
//System.out.println("a :"+a);
//System.out.println("b:"+b);
//}
public static void main(String[] args) {
Scanner Sc=new Scanner(System.in);
System.out.println("Ennter the two numbers: ");
int a=Sc.nextInt();
int b=Sc.nextInt();
System.out.println("a:"+a);
System.out.println("b:"+b);
a=a*b;
b=a/b;
a=a/b;
System.out.println("a :"+a);
System.out.println("b:"+b);
}
}


