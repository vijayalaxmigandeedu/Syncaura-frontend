package recursionprograms;

public class Primefactors {
public static void main(String[] args) {
	int n=20;
	int count;
	Primefactors(n);
}
public static boolean Primefactors(int n,int c){
	int c=0;
	for(int i=1;i<=n;i++) {
		if(n%i==0) {
			c++;
			}
			if(c==2)
				return true;
			else
				
				return false;
			
		}
	}
}


