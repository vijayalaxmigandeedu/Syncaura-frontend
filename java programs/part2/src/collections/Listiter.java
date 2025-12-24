package collections;
import java.util.*;
public class Listiter {
public static void main(String[] args)  {
ArrayList al=new ArrayList();
al.add(20);
al.add(50);
al.add(20.5);
al.add(90);
al.add(80);
al.size();
Iterator Itr=al.iterator();
//System.out.println(Itr.hasNext());
//System.out.println(Itr.next());
//System.out.println(al.iterator());
System.out.println("<<<<< forword iteration>>>>>");
while(Itr.hasNext()) {
	System.out.println(Itr.next());
}
System.out.println("<<<<backword iteration>>>>");
ListIterator cl=al.listIterator();
while(cl.hasPrevious()) {
	System.out.println(cl.previous());
}
System.out.println("<<<direct direction>>>>");
ListIterator ul=al.listIterator(al.size());
while(ul.hasPrevious()) {
	System.out.println(ul.previous());
}
}
}
