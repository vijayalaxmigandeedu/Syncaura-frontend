package arrays;
public class Arraymisselegivenrange {
public static void main(String[] args) {
	int a[]= {3,13,7,0,2,0,14,5,10,3,5};
	for(int i=0;i<=10;i++) {
		boolean found=false;
		 for(int num:a) {
			 if(num==i) {
				 found=true;
				 break;
			 }
		 }
			if(!found) {
				System.out.println(i+"");
			}
			
		
			
		}
	}
}

