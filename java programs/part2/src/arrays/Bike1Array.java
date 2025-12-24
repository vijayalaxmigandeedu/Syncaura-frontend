package arrays;

public class Bike1Array {
public static void main(String[] args) {
	Bike  [] b= {new Bike("tvs",95000),
			new Bike("hero",1150000),
			new Bike("bajaj",220000),
			new Bike("Royal Enfield",250000),
			new Bike("pulser",150000)};
				
	for(int i=0;i<b.length;i++) {
		System.out.println(b[i].brand+"-->"+b[i].price);
		}		
	 int avg=avg/b.length;
		System.out.println("print bike details > avg.price");
		for(Bike  e:b) {
			if(e.price>=avg) {
				
			}
				System.out.println(e);
			}
		}
		System.out.println("vowels bike name");
		
		for(int i=0;i<b.length;i++) {
			if(b[i].brand.charAt(0)=='a'||b[i].brand.charAt(0)=='e'||b[i].brand.charAt(0)=='i'|| b[i].brand.charAt(0)=='o'||b[i].brand.charAt(0)=='u')||
			b[i].brand.charAt(0)=='A'||b[i].brand.charAt(0)=='E'||b[i].brand.charAt(0)=='I'||b[i].brand.charAt(0)=='O'||
            b[i].brand.charAt(0)=='U'){
			 System.out.println(b[i]);
		}
		
	}
}

