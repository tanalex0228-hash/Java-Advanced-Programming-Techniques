import java.util.*;
public class week604 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new  Scanner(System.in);

		
		System.out.println("input n");
		int n = sc.nextInt();
		int count = 0 ; 
		int [] array = new int[n];
		boolean prime = true;
		
		for (int i = 2; i<n ; i++ ) {
			
			if (n%i==0) {
				
				prime = false;
			
				
				for (int j=count;j<n;j++) {
					
					array[j]=i;
					
				}
				count++ ;
				
			}
			
			
			
		}
		
		if(prime) {
			
			System.out.println(n+" is prime");
			
		}else {
			
			System.out.println(n+" not Prime");
			System.out.println("list of prime of "+n);
			for (int q=0; q<count ;q++) {
				
				System.out.println(array[q]);
				
				
			}
			System.out.println("total count = "+count);
			
			
		}
		
		
		
	}

}
