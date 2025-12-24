package constructor;

public class Phone {
String brand;
String color;
double price;
String RAM;

Phone(String brand,String color,double price,String RAM){
	this.brand=brand;
	this.color=color;
	this.price=price;
	this.RAM=RAM;
	System.out.println("phone properties are intialzed..");
	}
public void details() {
	System.out.println("phone details");
	System.out.println("brand name:"+this.brand);
	System.out.println("color:"+color);
	System.out.println("price:"+this.price);
	System.out.println("RAM:"+this.RAM);
	System.out.println("thank you visit again");

}
}