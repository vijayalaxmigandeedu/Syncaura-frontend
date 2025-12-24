package arrays;

public class Arrayduplicate {
	public static void main(String[] args) {
		int a[]= {7,12,4,3,6,7,3,10,10,20,7};
		int b[]=new int[a.length];
		b=a;
		
		for(int i=0;i<a.length;i++) {
			int d=0;
			for(int j=0;j<i;j++) {
				if(a[i]==a[j]) {
					d++;
					break;
					
				}
			}
			if(d!=0) {
				System.out.println(b[i]+"");
			}
		}
	}
}
