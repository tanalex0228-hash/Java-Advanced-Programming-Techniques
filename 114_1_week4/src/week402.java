import java.util.*;
import java.util.Collections;
import java.util.Random;

 
public class week402{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int i,p,periods,w,total = 0;
		double r = 0;
		
		System.out.println("請輸入本金");
		p = sc.nextInt();
		
		System.out.println("利率");
		r = sc.nextDouble();
		
		System.out.println("請輸入期數");
		periods = sc.nextInt();
		
		System.out.println("單例=0複利=1");
		w = sc.nextInt();
		
		if (w==0) {
			System.out.println("本金"+p);
			System.out.println("利率"+r);
			System.out.println("期數"+ periods);
			System.out.println("單利");
			
			for (i=0; i<periods; i++) {
				total+=(p*r);
			
			}
			total += p;
			System.out.println("tatal = "+ total);
			
		}else if (w==1) {
			
			System.out.println("本金"+p);
			System.out.println("利率"+r);
			System.out.println("期數"+ periods);
			System.out.println("複利");
			total=p;
			
			for (i=0; i<periods; i++) {
				total*=(1+r);
				
			}
			System.out.println("total = "+total);
			
			
		}else {
			System.out.println("fault");
			
		}
	
		
	}
	
}
	



/* 
 * 
 int i;

for (i=100 ; i>0 ; i-=1) {
	
	System.out.println(i);
	
}





int a,n,r,sum=0;

System.out.println("a");
a=sc.nextInt();
System.out.println("n");
n=sc.nextInt();
System.out.println("r");
r=sc.nextInt();

int i;
for (i=0;i<=n;i++) {


a*=r;

System.out.println(a);
}
*/

