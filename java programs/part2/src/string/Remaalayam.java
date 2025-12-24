package string;
public class Remaalayam {
public static void main(String[] args) {
	String s="malyaalam";
	
	for(int i=0;i<s.length();i++) {
		String s1=s.charAt(i)+"";
		
		for(int j=i+1;j<s.length();j++) {
			s1=s1+s.charAt(j);
			if(isPalin(s1)) {
				System.out.println(s1);
			}
			
		}
		
	}
}
 private static boolean isPalin(String s) {
	 String rev="";
	 for(int i=0;i<s.length();i++) {
		 rev=s.charAt(i)+rev;
		 
	 }
	 return s.equals(rev);
	
}
}


