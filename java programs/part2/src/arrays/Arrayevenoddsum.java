package arrays;

public class Arrayevenoddsum {
	public static void main(String[] args) {
		int a[]= {7,12,4,3,6,5};
	     int evensum=0;
	     int oddsum=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				evensum=evensum+a[i];
				
				
			}
			else {
				oddsum=oddsum+a[i];
			}
		}
		System.out.println(evensum);
		System.out.println(oddsum);
		
}
}
