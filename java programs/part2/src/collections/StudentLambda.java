package collections;
import java.util.ArrayList;
import java.util.Collections;
public class StudentLambda {
public static void main(String[] args) {
	String name;
	int id;
	double marks;
	int rank;
	public Student(String name,int id,double marks) {
		super();
		this.name=name;
		this.id=id;
		this.marks=marks;
		} 	
	public String toString() {
		if(this.rank!=0) {
			return"Student[name="+name+",id="+id+",marks="+marks+",rank="+rank+"]\n";
			}
		else
			return "Student[name="+name+",id="+id+",marks="+marks+"]\n";
	}
	

}

@Override
public int compareTo(StudentLambda b) {
	if(this.marks>b.marks)
		return 50;
}
if(this.id<b.id) {
	return -50;
}
return 0;
}
}

