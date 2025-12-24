package decision;

public class markspercentage {
public static void main(String[] args) {
	int m1=95;
	int m2=92;
	int m3=89;
	int m4=85;
	int m5=50;
	double avg=(m1+m2+m3+m4+m5)/5;
	if(avg>=90)
		System.out.println("grade A");
	else if(avg>=75)
		System.out.println(" grade B");
	else if (avg>=65)
		System.out.println("grade C");
	else if(avg>=50)
			System.out.println("grade D");
	else
			System.out.println("fail" );
				
	
		
}
}
