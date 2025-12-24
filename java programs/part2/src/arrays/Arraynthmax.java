package arrays;

public class Arraynthmax {
public static void main(String[] args) {
	int a[]= {8,7,9,5,10,9,7,3,5};
	int nthmax=Integer.MAX_VALUE;
	int n=1;
	for(int i=1;i<=n;i++) {
		int max=Integer.MIN_VALUE;
		for(int j=0;j<a.length;j++) {
			if(a[j]>max && a[j]<nthmax) {
				max=a[j];
			}
		}
		nthmax=max;
	}
	System.out.println(nthmax);
}
}
