package collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Hashmap1 {
	public static void main(String[] args) {
		Map<Integer,String>m=new HashMap<Integer,String>();
		m.put(100,"java");
		m.put(105,"sql");
		m.put(150,"web");
		m.put(120,"api");
		m.put(110,"advance java");
		m.put(180,"manual testing");
		System.out.println(m);
		//System.out.println(">>>>>accessing map objects<<<<<");
		System.out.println(">>>>>>accessing by using EntrySet()<<<<<<<<<<");
		Set s=m.entrySet();
		for(Object e:s) {
		System.out.println(e);
		}
		System.out.println(">>>>>accessing only key objects<<<<<");
		 s=m.keySet();
		Iterator itr=s.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
			}
		System.out.println(">>>>>accesing only values objects<<<<<<");
		Collection c=m.values();
		for(Object e:c) {
			System.out.println(e);
		}
	}
}
