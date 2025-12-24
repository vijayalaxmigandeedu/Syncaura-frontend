package string;

public class Palindromstr {
public static void main(String[] args) {
	String s=" hai madam hello malayalam ";
	String str[]=s.split(" ");
	for(int i=0;i<str.length;i++) {
		String s1=str[i];
		String rev= "";
		for(int j=0;j<s1.length();j++) {
			rev=s1.charAt(j)+rev;
			
		}
		if(s1.equals(rev)) {
			System.out.println(s1);
		}
	}
}
}
