package constructor;

public class Laptopconchain {
String brand;
String color;
double price;
String Ram;
String processor;
public Laptopconchain(String brand,String color){
	this.brand=brand;
	this.color=color;
	
	System.out.println("laptop 2 properties intialized");
	}
     public Laptopconchain(String brand,String color,double price) {
this(brand,color);
this.price=price;
System.out.println("laptop 3 properties intialized");
}
     public Laptopconchain(String brand,String color,double price,String Ram) {
    	 this(brand,color,price);
    	 this.Ram=Ram;
    	 System.out.println("laptop 4 properties intialized"); 
     }
     
     public Laptopconchain(String brand,String color,double price,String Ram,String processor) {
    	 this(brand,color,price,Ram);
    	 this.processor=processor;
    	 System.out.println("laptop 5 properties intialized"); 
}
    
     }
    
    	 
    	
    		
    	


