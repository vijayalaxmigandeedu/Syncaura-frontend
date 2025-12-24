package collections;

public class UserLambda {
public static void main(String[] args) {
	System.out.println("main starts");
//	DemoLambda d=(int n)->{
//		system.out.println("demolambda implements");
//		System.out.println(n);
//		System.out.println("hai");
//		};
//		System.out.println(d);
//		System.out.println(10);
		DemoLambda d=(x+y)-> x+y;
			System.out.println("return implements");
//			return x+y;
		};
//		d.add(40,50);
//		d.add(5,49);
		System.out.println(d.add(3,37));
		System.out.println("main ends");
	

}
}
