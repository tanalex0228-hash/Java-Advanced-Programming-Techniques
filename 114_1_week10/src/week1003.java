import java.util.*;
public class week1003 {
	public static void main(String[] args) {
	int[]a = {1,2,3,4,5} ;
	change(a);//傳給副程式整個記憶體位置
		for(int i=0; i <a.length ; i++) {
			System.out.printf("a[%d]=%d\n",i,a[i]);//對於副程式回傳的數值依序印出
		}
	}
	
	public static void change(int[]a) {//依序接收主程式傳入的記憶體位置
		for(int i=0; i <a.length ; i++) {
			a[i]*=2;//對於主程式傳入陣列a的每一個記憶體位置的數值乘以2再放回去
		}
	}
	
	
	
	
	public static int FindMax(int p , int q ) {
		if (p > q) {
			return(p);
		}else {
			
			return(q);
		}
		
		
		
	}
	
	
	
}
