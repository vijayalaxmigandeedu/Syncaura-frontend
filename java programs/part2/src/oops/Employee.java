package oops;

public class Employee {
String Name;
int ID;
double Salary;
String Designation;
 
public void Details(){
	System.out.println("Name is:"+this.Name);
	System.out.println("ID is:"+this.ID);
	System.out.println("Salary is:"+Salary);
	System.out.println("Designation is:"+Designation);
}
public static void Info() {
	System.out.println("Employee details saved succesfully....");
	}
}
