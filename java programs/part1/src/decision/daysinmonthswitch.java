package decision;

public class daysinmonthswitch {
public static void main(String[] args) {
	String months="january";
	switch(months) {
	case "january","march","may","july","august","october","december"->{
		System.out.println(months+" 31 days");
	}
	case "april","june","september","november"->{
		System.out.println(months+"30 days ");
	}
	case "february" ->{
		System.out.println(months+"february 28 or 29 days ");
	}	
	
	default->{
		System.out.println(" Invalid month ");
	}
		
	
	
	}
	
}
}
