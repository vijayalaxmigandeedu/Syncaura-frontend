package twodarray;

public class Seclargest {
public static void main(String[] args) {
	int a[][]= {{10,20,30,100,50,90},{40,50,60,30,90,20}};
	int max=Integer.MIN_VALUE;
	int smax=Integer.MIN_VALUE;
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a[i].length;j++) {
			if(a[i][j]>max) {
				smax=max;
				max=a[i][j];
				
			}
			else if(a[i][j]!=max && smax<a[i][j]) {
				
			}
		}
	}
	System.out.println(smax);
}
}
