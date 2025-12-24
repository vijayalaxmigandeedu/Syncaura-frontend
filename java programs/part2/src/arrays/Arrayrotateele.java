package arrays;

import java.util.Arrays;

public class Arrayrotateele {
public static void main(String[] args) {
	int a[]= {10,20,30,40,50};
	int n=2;
	System.out.println("before rotation:"+Arrays.toString(a));
	for(int i=1;i<=n;i++) {
		int last=a[0];
		for(int j=0;i<a.length-1;j++) {
			a[j]=a[j+1];
			
		}
		a[a.length-1]=last;
	}
		System.out.println("After rotation:"+Arrays.toString(a));	
}
}