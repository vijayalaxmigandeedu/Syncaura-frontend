package arrays;

public class Array2ndmin {
	public static void main(String[] args) {
		int a[]= {7,12,4,3,6,7,3,10,10,20,7};
		int min=Integer.MAX_VALUE;
		int smin=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				smin=min;
				min=a[i];
				
			}
			else if(a[i]!=min && smin>a[i])
				smin=a[i];
		}
		System.out.println(smin);
	}
}
