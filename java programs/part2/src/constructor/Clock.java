package constructor;

public class Clock {
private int hr;
private int min;
private int sec;
public Clock(int hr,int min,int sec) {
	this.hr=hr;
	this.min=min;
	this.sec=sec;
	}
public void setHr(int hr) {
	if(hr>=1&&hr<=12)
		this.hr=hr;
	else
		System.out.println("Enter valid hour machha..");
}
public int getHr() {
	return this.hr;
}
public void setMin(int min) {
	if(min>=1&&min<=59)
		this.min=min;
	else
		System.out.println("Enter valid minute machha...");
}
public int getMin() {
	return this.min;
}
public void setSec(int sec) {
	if(sec>=1&&sec<=59)
		this.sec=sec;
}
public int getSec() {
	return this.sec;
}
public void showTime() {
	System.out.println(hr+":"+min+":"+sec);
}
}
