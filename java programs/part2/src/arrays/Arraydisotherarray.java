package arrays;

public class Arraydisotherarray {
	public static void main(String[] args) {
		int a[] = { 10, 10, 20, 30, 10, 20 };
		int visit = -1;
		int distinct = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					a[j] = visit;
				}
			}
			if(a[i]!=visit) {
				distinct++;
			}
			
		}
		System.out.println(distinct);
		int dis[] = new int[distinct];
		int index = 0;

		for (int i = 0; i < a.length; i++) {
			if (a[i] != visit) {
				dis[index] = a[i];
				index++;
			}
		}
		for (int k : dis) {
			System.out.println(k);

		}
	}
}
