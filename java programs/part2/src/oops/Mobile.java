package oops;

public class Mobile {
public static void main(String[] args) {
	Contact c1=new Contact();
	c1.name="Krishna";
	c1.phn=9638527410l;
	c1.save();
	c1.Details();
	Contact c2=new Contact();
	c2.name="Radha";
	c2.phn=9876543210l;
	c2.save();
	c2.Details();
	}
}
