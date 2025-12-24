package constructor;

public class Student {
String name;
	int ID;
	double Tenthper;
	double Interper;

Student(String name,int ID,double Tenthper,double Interper){
	this.name=name;
	this.ID=ID;
	this.Tenthper=Tenthper;
	this.Interper=Interper;
	System.out.println("Student details intialized properly");
	}
Student(String name,int ID,double Tenthper){
	this.name=name;
	this.ID=ID;
	this.Tenthper=Tenthper;
	System.out.println("Student details intialized properly");
	}
public void details() {
	System.out.println("name is:"+name);
	System.out.println("ID is:"+ID);
	System.out.println("Tenthper is:"+Tenthper);
	if(Interper!=0){
		System.out.println("Interper is:"+Interper);
}
}
}

