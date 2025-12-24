package constructor;

public class Demo1 {
int a,b,c;
public Demo1(int a,int b) {
	this.a=a;
	this.b=b;
	System.out.println("from 2arg constructor..");
}
public Demo1(int a,int b,int c) {
//	this.a=a;
//	this.b=b;
	this(a,b);
	this.c=c;
	System.out.println("from 3arg constructor");
}
public static void main(String[] args) {
	Demo1 d=new Demo1(10,20,30);
	System.out.println(d.a);
	System.out.println(d.b);
	System.out.println(d.c);
}

}
