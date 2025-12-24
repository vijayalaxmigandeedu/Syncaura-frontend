package recursionprograms;

public class Perfectnumber {
public static void main(String[] args) {
	 int n=8;
	 int sum=Factorialsum(n,1,0);
			 System.out.println(sum);
	  }
  public static int Factorialsum(int n,int i,int sum) {
			if(i<=n) {
				if(n%i==0)
					sum+=i;
				return Factorialsum(n,i+1,sum);
			}else
				return sum;
			
	
	
	
}
}
