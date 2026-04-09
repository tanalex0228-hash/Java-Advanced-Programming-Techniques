import java.util.Scanner;
public class week701 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入一個整數");
		
		int k = 0 , sum=0 ;
		int n = sc.nextInt();
		int [] array = new int[n];//陣列大小（根據使用者提供之後才宣告大小）
		
		
		for (int i=2 ; i<=n ; i++ ) {
			boolean prime = true ; 
			
			for (int j=2 ; j<=i-1&&prime ; j++ ) {
				if(i%j==0)
					prime=false;
			}
				
			if(prime) {
				System.out.println(i+" is prime");
				array[k]=i;
				k++;
				sum+=i;
				}//這個括號超級重要！！！因為如果if條件沒括號
				//系統只會把條線下面那“一行”視為條件式
					
				
				
			
			
		}
		for (int i=0; i<k ; i++) {
			System.out.print(array[i]+" ");
			
		}System.out.println("sum = "+sum);

	}

}
