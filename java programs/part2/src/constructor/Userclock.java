package constructor;

public class Userclock {
public static void main(String[] args) {
	Clock c=new Clock(8,45,58);
	c.showTime();
	c.setHr(2);
	c.setMin(24);
	c.setSec(35);
	System.out.println(c.getHr());
	System.out.println(c.getMin());
	System.out.println(c.getSec());
	c.showTime();
		
}
}
