import java.util.Scanner;
public class week603 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int a  , n ,value ; 
		System.out.println("輸入項數");
		n = sc.nextInt();
		

		int [] array = new int[n];

		
		
		for(int i=1 ; i<=n ; i++) {
			
			if(i==1) {
				a=1;
				array[i-1]=a;
				System.out.println("F("+i+")= "+ a);
				
			}else if (i==2) {
				
				a=1;
				array[i-1]=a;
				System.out.println("F("+i+")= "+ a);
				
			}else {
				
				array[i-1]=array[i-2]+array[i-3];
				System.out.println("F("+i+")= "+ array[i-1]);
				
				
				
				
				
			}
			
			
			
		}
		
		/*
		int [] array = new int[n];
		
		for (int i = 0 ; i<n ; i++ ) {
	
			value = a+(d*i);
			array[i]=value;
			
		}
			
		for (int i = 0 ; i<10 ; i++ ) {
			
			System.out.println(array[i]);
			
		}*/
			
	
			
		
		
	}

}
