package recursionprograms;

public class Givennumberdigit {
public static void main(String[] args) {
	int n=1234;
	print(n);
	}
public static void print(int n,int digit) {
	if(n>0) 
		int digit=n%10;
	System.out.print(digit);
	n=n/10;
	print(n=n/10);
}

}


