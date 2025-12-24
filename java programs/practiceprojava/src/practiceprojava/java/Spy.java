package practiceprojava.java;
public class Spy {
	public static void main(String[] args) {
		 int n=156;
		 int sum=0,prod=1;
		 while(n!=0) {
			 int digit=n%10;
			 sum+=digit;
			 prod*=digit;
			 n/=10;
			  }
		 if(sum==prod)
			 System.out.print("SPY");
		 else
			 System.out.print("NOT SPY");
		
}
}
