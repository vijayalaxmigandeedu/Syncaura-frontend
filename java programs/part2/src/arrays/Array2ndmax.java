package arrays;

public class Array2ndmax {
	public static void main(String[] args) {
		int a[]= {7,12,4,3,6,7,3,10,10,20,7};
		int max=Integer.MIN_VALUE;
		int smax=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				smax=max;
				max=a[i];
			}	
			else if(a[i]!=max && smax<a[i]) {
				
			}
			
			
		}
		System.out.println(smax);
}
}


