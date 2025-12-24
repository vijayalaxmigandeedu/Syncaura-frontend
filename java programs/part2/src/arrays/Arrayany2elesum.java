package arrays;

public class Arrayany2elesum {
public static void main(String[] args) {
	int a[]= {3,4,7,1,2,0,6,5};
	int TE=5;
	for(int i=0;i<a.length;i++) {
		for(int j=i+1;j<a.length;j++) {
			if(a[i]+a[i+1]==TE) {
				System.out.println(a[i]+","+a[i+1]);
			}
		}
		
	}
	
	
}
}

