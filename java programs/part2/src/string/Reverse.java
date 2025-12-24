package string;

public class Reverse {
public static void main(String[] args) {
	String s="java sql web api";
	String reverse="";
	String str[]=s.split(" ");
	for(int i=0;i<str.length;i++) {
		String s1=str[i];
		String rev="";
		for(int j=0;j<s1.length();j++) {
			rev=s1.charAt(j)+rev;
			
		}
		reverse=reverse+rev+" ";
		}
	System.out.print(reverse);
}
}
