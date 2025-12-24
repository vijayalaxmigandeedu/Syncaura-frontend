package constructor;

public class Car {
String brand;
double price;
String color;

Car(String brand,double price,String color){
//	global var=local var
	this.brand=brand;
	this.price=price;
	this.color=color;
	System.out.println("car properties are intialzed..");
}
public void details() {
	System.out.println("car details");
	System.out.println("car name:"+this.brand);
	System.out.println("price:"+price);
	System.out.println("color:"+this.color);
	System.out.println("thank you visit again");

}
}
