package recursionprograms;
public class Factorialsum {
public static void main(String[] args) {
	int n=145;
	int sum=0;
	if(sum==n)
		System.out.print(n);
}
public static int findfactorial(int digit) {
	int fact=1;
	for(int i=digit;i>=1;i++) {
		fact*=i;
	}
	return fact;
}
public static boolean Strong(int n) {
	int temp=n;
	int sum=0;
	while(temp!=0) {
		int digit=temp%10;
		sum+=findfactorial(digit);
		temp/=10;
	}
	return sum==n;
}
}


  



