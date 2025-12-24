package collections;
import java.util.*;


public class Listmethods {
	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		   al.add(10);
		   al.add(20.5);
		   al.add("java");
		   al.add(10);
		   al.add(300);
		   al.add(true);
		   al.add(50);
		   al.add(2,"krish");
		   al.add(5,"radha");
		   System.out.println(al.get(4));
		   System.out.println(al.get(2));
		   System.out.println(al.indexOf(5));
		   
		   System.out.println(al.set(3,"null"));
		   System.out.println(al.remove(3));
		   
		}
		}


