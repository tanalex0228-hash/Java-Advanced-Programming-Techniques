import java.util.*;
public class week1205 {

	public static void main(String[] args) {
		//int [] a = {10,20,30,40,50};
		//int b=5;
		System.out.println(fibr(6));
		
	}
	
	public static int fibr(int a) {
		if (a==1)
			return(1);//遞迴停止條件（必要！！）
		else if (a==2)
			return(1);
		else
			return(fibr(a-1)+fibr(a-2));
	}
	
	public static int fac(int a) {
		int p=1;
		for (int i=1;i<=a ; i++)
			p*=i;
		return (p);
	}
	
	
	public static void reverse(int [] a) {
		int [] b = new int[a.length];
		for (int i=0;i<a.length;i++)
			b[a.length-i-1]=a[i];
		for (int i=0;i<a.length;i++)
			a[i]=b[i];
	}

	
	public static void list(int [] a) {
		System.out.print("{"+a[0]);
		for(int i=1 ; i<a.length ; i++)
			System.out.print(","+a[i]);
		System.out.println("}");
	}

}
