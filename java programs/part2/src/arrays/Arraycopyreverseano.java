package arrays;

import java.util.Arrays;

public class Arraycopyreverseano {
public static void main(String[] args) {
	int a[]= {10,20,30,40,50};
	int b[]= new int[a.length];
	for(int i=0;i<b.length;i++) {
		int first =a[a.length-1];
		for (int j=a.length-1;j>0;j--) {
		a[j]=a[j-1];
	}
	a[0]=first;
	b[j]=a[i];
}
	System.out.println(Arrays.toString(b));
}
}
