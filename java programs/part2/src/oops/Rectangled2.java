package oops;

public class Rectangled2 {
	double length;
	double breadth;
	double height;
	

	public void twodrectangle() {
		System.out.println("length is:"+length);
		System.out.println("breaedth is:"+breadth);
		}
	public void threedrectangle() {
		System.out.println("length is:"+length);
		System.out.println("breaedth is:"+breadth);
		System.out.println("height is:"+height);
	}
	public void twodarea(){
		 double area1;
		 area1=length*breadth;
		System.out.println("twoarea:"+ area1);
		}
	public void threearea(){
		double area2;
		area2=length*breadth*height;
		System.out.println("threearea:"+ area2);
		}
}
