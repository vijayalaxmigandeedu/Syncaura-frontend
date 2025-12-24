package decision;

public class Rectanglenonparareturn {
public static int area() {
	int l=20;
	int b=30;
	System.out.println(l*b);
	return(20*30);
}
public static int perimeter() {
	int l=20;
	int b=30;
	System.out.println(2*(l+b));
	return(2*(20+30));
	}
public static void main(String[] args) {
	area();
	perimeter();
	}
}