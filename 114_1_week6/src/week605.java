import java.util.*;
public class week605 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new  Scanner(System.in);

		
		System.out.println("input n");
		int n = sc.nextInt();
		int count = 0 ; 
		int [] array = new int[n];//陣列大小（根據使用者提供之後才宣告大小）
		
		
		for (int i = 2; i<=n ; i++ ) {
			boolean prime = true;
			
			for (int k = 2 ; k < i&&prime ;k++) {	
				if (i%k==0) {
					
					prime = false;
					
				}
			
			}
			if (prime) {
				array[count] = i;
					count++ ;
				}
			
			
		}
		


			System.out.println("list of prime of "+n);
			for (int q=0; q<count ;q++) {
				
				System.out.println(array[q]);
				
				
			}
			System.out.println("total count = "+count);
			
			
		
		
		
		
	}

}
