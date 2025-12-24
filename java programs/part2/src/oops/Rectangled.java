package oops;

public class Rectangled {
	public static void main(String[] args) {
		Rectangled2 R1=new Rectangled2();
		R1.length=10;
		R1.breadth=20;
		R1.twodrectangle();
		R1.twodarea();

		Rectangled2 R2=new Rectangled2();
		R2.length=10;
		R2.breadth=20;
		R2.height=30;
		R2.threedrectangle();
		R2.threearea();

}
}