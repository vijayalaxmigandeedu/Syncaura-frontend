package arrays;

public class Arraytarget {
public static void main(String[] args) {
	int a[]= {7,12,4,4,6,5};
	int t=17;
	int found=0;
	for(int i=0;i<a.length;i++) {
		if(t==a[i]) {
			System.out.println("target element found");
			found++;
			break;
		}
	}
	if(found==0) {
		System.out.println("element not found in array");
	}
}

}
