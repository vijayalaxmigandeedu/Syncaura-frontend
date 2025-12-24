package twodarray;

public class Sub2matrix {
	public static void main(String[] args) {
		int a[][]= {{2,4},
			    {5,6}};
	int b[][]= {{1,3},
			    {2,5}};
	
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a[i].length;j++) {
			System.out.print(a[i][j]-b[i][j]+" , ");
		}
		System.out.println();
	}
}
}
