import java.util.*;
public class week601
{

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO Auto-generated method stub
		System.out.println("input a n");
		int n = sc.nextInt();
		
		for (int i=1 ; i<=n ; i++) {
			
			System.out.println(i);
			
		}
		
		int i = 1 ;
		while(i<=n) {
			
			//可能一次都沒做就離開了
			
			System.out.println(i);
			i++;
			
		}
		
		i=1;
		do {
			System.out.println(i);
			i++;
			
		}while(i<=n);
		
		
		
		
		
		
		
		/*
		System.out.println("input a n");
		int n = sc.nextInt();
		boolean prime = true;
		
		for (int i = 2; i<n&&prime ; i++ ) {
			
			if (n%i==0) {
				
				prime = false;
				
			}
			
			
			
		}
		
		if(prime) {
			
			System.out.println(n+" is prime");
			
		}else {
			
			System.out.println(n+" not Prime");
			
		}*/
		
		
		
		
		/*
		
		System.out.println("input a n");
		int n = sc.nextInt();
		for (int i = 2; i<n ; i++ ) {
			
			if (n%i==0) {
				
				System.out.println("not ");
				
			}
			
			
			
		}*/
		
		
		
		
		/*
		System.out.println("input a n");
		int n = sc.nextInt();
		int k = 1;
		
		for (int i = 1 ; i<=n ; i++) {
			
			k*=i; //product=product*i
			
			
		}
		System.out.printf("%d!=%d",n,k);
		*/

	}

}
