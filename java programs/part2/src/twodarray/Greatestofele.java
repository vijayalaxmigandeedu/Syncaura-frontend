package twodarray;

public class Greatestofele {
public static void main(String[] args) {
	int a[][]= {{10,20,30},{40,50,60}};
	int max=Integer.MIN_VALUE;
for(int i=0;i<a.length;i++) {
	for(int j=0;j<a[i].length;j++) {
		if(a[i][j]>max) {
			max=a[i][j];
		}
	}
}
System.out.println(max);
}
}
