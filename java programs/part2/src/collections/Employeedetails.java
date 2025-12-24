package collections;

import java.util.ArrayList;

public class Employeedetails {
	String name;
	int id;
	double salary;
	String job;
	 public Employeedetails(String name,int id,double salary,String job) {
		 this.name=name;
		 this.id=id;
		 this.salary=salary;
		 this.job=job;
		 
	 }
	
	public void details() {
		System.out.println("name is:"+name);
		System.out.println("ID is:"+id);
		System.out.println("salary is:"+salary);
		System.out.println("job is:"+job);
	}
}


