package recursionprograms;

public class Askeycap {
public static void main(String[] args) {
	cap('A','Z');
	}
public static void cap(char s,char e) {
	if(s<=e) {
		System.out.println(s+"->"+(int)s);
		cap((char)(s+1),e);
		}else
			return;
	
	}
	
}
