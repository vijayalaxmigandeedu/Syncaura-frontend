package arrays;

public class Arrayprime {
public static void main(String[] args) {
	int a[]= {7,12,4,3,6,5};
	for(int i=0;i<a.length;i++) {
		isprime(a[i]);{
			System.out.println(a[i]);
		}
	}
}
public static boolean isprime(int n) {
	 
	int count=0;
	for(int i=1;i<=n;i++) {
		if(n%i==0) {
			count++;
		}
	}
	return count==2;
}
}
