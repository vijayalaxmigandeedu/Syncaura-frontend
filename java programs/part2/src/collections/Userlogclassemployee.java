package collections;

import java.util.ArrayList;
import java.util.ListIterator;

public class Userlogclassemployee {
public static void  main(String[] args) {
	ArrayList<Employeedetails> e=new ArrayList<Employeedetails>();
	e.add(new Employeedetails( "krish",123,12000,"tester"));
	e.add(new Employeedetails("radha",124,13000,"developer"));
	e.add(new Employeedetails("vijaya",242,15000,"hr"));
	e.add(new Employeedetails("shiva",431,20000,"trainer"));
	e.add(new Employeedetails("hari",432,24000,"deveps"));
	e.add(new Employeedetails("mouni",435,27000,"tracker"));
	System.out.println(e);
	ListIterator<Employeedetails> Itr=e.listIterator(e.size());
	System.out.println(">>>> task-1: accessing only employee names<<<");
	while(Itr.hasPrevious()) {
		System.out.println(Itr.previous().name);
	        }
	System.out.println(">>>> task-2: avg salary<<<");
	double avg=0.0;
	for(Employeedetails e1:e) {
		avg=avg+e1.salary;
		}
	avg=avg/e.size();
	System.out.println(avg);
	System.out.println(">>>> task-3: e1 sal>= avg salary<<<");
	ArrayList<Employeedetails> al=new ArrayList<Employeedetails>();
	for(Employeedetails e1:e) {
		if(e1.salary>=avg) {
			al.add(e1);
		}
		}
	System.out.println(al);
	System.out.println(">>>> task-4: vowels<<<");
	double max=0.0;
	String name="";
	for(Employeedetails e1:e) {
		if(e1.salary>max) {
		max=e1.salary;
	name=e1.name;
		}
		System.out.println(name+""+max);
	}
	
}
}
