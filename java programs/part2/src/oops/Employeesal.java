package oops;

public class Employeesal {
	public static void main(String[] args) {
		Employee E1=new Employee();
		E1.Name="Mounika";
	    E1.ID=123;
	    E1.Salary=30000l;
	    E1.Designation="Trainer";
	    E1.Details();
	    E1.Info();

	    Employee E2=new Employee();
		E2.Name="Vijayalaxmi";
	    E2.ID=134;
	    E2.Salary=50000l;
	    E2.Designation="Manager";
	    E2.Details();
	    E2.Info();
	     if(E1.Salary>E2.Salary)
	    	 E1.Details();
	     else
	    	 E2.Details(); 
	    	

	}
}
