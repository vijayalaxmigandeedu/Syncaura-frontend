package collections;
import java.util.ArrayList;
import java.util.Collections;

public class Bikeblueprint {
public static void main(String[] args) {
	ArrayList<Bike> al=new ArrayList<Bike>();
	
	al.add(new Bike ("tvs",115000));
	al.add(new Bike("bajaj",95000));
	al.add(new Bike("Royal enfield",315000));
	al.add(new Bike("r15",225000));
	System.out.println(">>>>>before sorting<<<<<");
	System.out.println(al);
	System.out.println(">>>>after sorting<<<<");
	Collections.sort(al);
	System.out.println(al);
}
}
