package arrays;

public class Arrayfibonacciele {
public static void main(String[] args) {
	int a[]= {3,4,9,5,7,0,10};
	for(int i=0;i<a.length-1;i++) {
		if(fib(a[i])) {
			System.out.println(a[i]);
		}
	}
}
	
	
public static boolean fib(int n) {
		int a=0;
		int b=1;
		while(a<=n) {
			if(n==a) {
				return true;
			}
			int c=a+b;
			a=b;
			b=c;
		}
		return false;
	

}
}
