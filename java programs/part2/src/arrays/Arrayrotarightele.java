package arrays;

import java.util.Arrays;

public class Arrayrotarightele {
	public static void main(String[] args) {
		int a[]= {10,20,30,40,50};
		
		int n=2;
		System.out.println("before rotation:"+Arrays.toString(a));
		for(int i=0;i<=n;i++) {
			int last=a[a.length-1];
			for(int j=a.length-1;j>0;j--) {
				a[j]=a[j-1];
				
			}
			a[0]=last;
			
		}
		
		System.out.println("After rotation:"+Arrays.toString(a));	
}
}
