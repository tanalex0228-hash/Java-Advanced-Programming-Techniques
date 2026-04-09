import java.util.*;
public class week1502 {

	public static void main(String[] args) {
	int birth_day=birthday(1,365);
	String birth_day_format = transformer(birth_day);
	System.out.println(transformer(birth_day));
	checker(birth_day_format);
	}
	
	
	public static void checker(String birth_day_form) {
		
		String [] memory = new String [10];
		for(int i=0 ; i<10 ;i++) {
			int birth_day = birthday(1,365);
			String birth_day_format = transformer(birth_day);
			memory[i]=birth_day_format;
			
		for (int j = 0; j < memory.length; j++) {
		    System.out.println((i + 1) + " : " + memory[i]);
		   }
		}
	}
	
	
	public static String transformer(int birth_day) {
		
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
		}
		String birth_day_format = (month+"月"+day+"日");
		return birth_day_format;
		
	}
	
	
	
	public static int birthday(int a, int b) {
		return((int) (Math.random()*(b-a+1)+a));
		
	}
}
	
	
