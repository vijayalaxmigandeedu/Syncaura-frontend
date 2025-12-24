package arrays;

public class Arrayminvalue {
	public static void main(String[] args) {
		int a[]= {7,12,4,13,6,5};
		int min=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				min=a[i];
				
			}
		}
		 System.out.println(min);
}
}
