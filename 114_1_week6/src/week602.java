import java.util.Scanner;
public class week602 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int a , d  , n ,value ; 
		System.out.println("輸入首項");
		a = sc.nextInt();
		
		System.out.println("輸入公差");
		d = sc.nextInt();
		
		System.out.println("輸入項數");
		n = sc.nextInt();
		
		
		
		
		
		
		int [] array = new int[n];
		
		for (int i = 0 ; i<n ; i++ ) {
	
			value = a+(d*i);
			array[i]=value;
			
		}
			
		for (int i = 0 ; i<10 ; i++ ) {
			
			System.out.println(array[i]);
			
		}
			
	
			
		
		
	}

}
