package arrays;

public class Arrayadjusentsum {
public static void main(String[] args) {
	int a[]= {3,2,4,7,-2,6,0,5};
	int TE=5;
	for(int i=0;i<a.length-1;i++) {
		if(a[i]+a[i+1]==TE) {
			System.out.println(a[i]+","+a[i+1]);
		}
	}
	
	
	
}
}

