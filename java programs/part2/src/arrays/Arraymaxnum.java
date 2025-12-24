package arrays;

public class Arraymaxnum {
public static void main(String[] args) {
	int a[]= {7,12,4,13,6,5};
	int max=Integer.MIN_VALUE;
	for(int i=0;i<a.length;i++) {
		if(a[i]>max) {
			max=a[i];
			
		}
	}
	 System.out.println(max);
	}
}
