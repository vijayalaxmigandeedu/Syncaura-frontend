package collections;

public class Bike implements Comparable <Bike>{

	String brand;
	double price;
	public Bike(String brand,double price) {
		super();
		this.brand=brand;
		this.price=price;
		}
	@Override
	public String toString() {
		return "Bikeblueprint [brand=" + brand + ", price=" + price + "]\n";
	}
//	public int compareTo(Bike b) {
//		if(this.price>b.price) {
//			return 50;
//			}
//		if(this.price<b.price) {
//			return -80;
//			
//	}
//		return 0;	}
	public int compareTo(Bike b) {
		if(this.brand.compareTo(brand)>b.brand.compareTo(brand)) {
			return 50;
			}
		if(this.brand.compareTo(brand)<b.brand.compareTo(brand)) {
			return -80;
			
	}
		return 0;	}
	
	
}
