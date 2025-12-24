package arrays;

public class Arrayunique {
	public static void main(String[] args) {
		int a[]= {7,12,4,3,6,7,3,10,10,20,7};
		for(int i=0;i<a.length;i++) {
			int count=0;
			for(int j=0;j<a.length;j++) {
				if(a[i]==a[j]) {
					count++;
					
				}
			}
			if(count==1) {
				System.out.println(a[i]);
			}
		}
	}
}
