package arrays;

public class Arraydistinctprime {
	public static void main(String[] args) {
		int a[] = { 10,7,9,10,5,7,5 };
		int visit = -1;
		int distinct = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					a[j] = visit;
				}
			}
			if(a[i]!=visit && isPrime(a[i])) {
				distinct++;
			}
			
		}
		System.out.println(distinct);
		int dis[] = new int[distinct];
		int index = 0;

		for (int i = 0; i < a.length; i++) {
			if (a[i] != visit && isPrime(a[i])) {
				dis[index] = a[i];
				index++;
			}
		}
		for (int k : dis) {
			System.out.println(k);

		}
	}
	public static boolean isPrime(int n) {
		int c=0;
		int i=1;
		while(i<=n) {
			if(n % i ==0 ) {
				c++;
				
				
			}
			i++;
		}
		return c==2;
	}
}
