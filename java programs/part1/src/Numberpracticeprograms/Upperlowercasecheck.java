package Numberpracticeprograms;
import java.util.Scanner;
public class Upperlowercasecheck {
public static void main(String[] args) {
	System.out.println(" enter the characer: ");
	Scanner Sc=new Scanner(System.in);
	char c = Sc.next().charAt(0);
//	if(c>='A' && c<='Z')
//		System.out.println(c+ " is in uppercase");
//	else if(c>='a' && c<='z')
//		System.out.println(c+ " is in lowercase");
//	else
//		System.out.println("wrong input");
// 
	if(Character.isLowerCase(c))
		System.out.println(" Lowercase");
	else
		System.out.println(" Uppercase");
	if(Character.isUpperCase(c))
		System.out.println(" Uppercase");
	else
		System.out.println(" Lowercase");
	
	}
}