import java.util.*;
public class week1501 {

	public static void main(String[] args) {
	int birth_day=birthday(1,365);
	int  day = birth_day ;
	int  month = 0;
	int []year ={31,28,31,30,31,30,31,31,30,31,30,31};
	for(int i=0;i<year.length;i++) {
		if(day>year[i]) {
			day -= year[i];
		}else {
			month=i+1;
			break;
		}
	}System.out.println(month+"月"+day+"日");
		
}
	
	
	
	
	
	public static int birthday(int a, int b) {
		return((int) (Math.random()*(b-a+1)+a));
		
	}
}
	
	
