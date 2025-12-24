package decision;

public class databaceelseifladder {
public static void main(String[] args) {
	int dbid=123;
	int dbpwd=321;
	int loginid=123;
    int loginpwd=321;
	if(dbid==loginid && dbpwd==loginpwd)
	System.out.println(" wellcome to home page" );
	else if(dbid==loginid && dbpwd!=loginpwd)
	System.out.println(" invalid login");
	else if (dbid!=loginid && dbpwd==loginpwd)
	System.out.println(" invalid password");
	else
    System.out.println("get lost");
	  
}
}
