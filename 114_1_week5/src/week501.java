import java.util.*;
public class week501 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in );

		
		System.out.println("輸入d");
		int d;
		d = sc.nextInt();
		
		for (int i=1; i<=d; i++) {
			for (int j=d; j>=i; j--) {
			//	System.out.println(i+"x"+j+"="+i*j+" ");
				System.out.printf(" ");
			}for (int k=1; k<=2*i-1; k++) {
				System.out.printf("*");
			}System.out.println();
		}
		
		for (int k=1; k<=d; k++) {
			for (int m=1; m<=k; m++) {
				
					System.out.printf(" ");
			}for (int l=d; l>=k+1; l--) {
				System.out.printf("*");
				
			}for (int l=d; l>=k; l--) {
				System.out.printf("*");
				
			}System.out.println();
		}
			
		
		
		
		
		
		
		/*
		
		for (int i=1; i<=10; i++) {
			for (int j=10; j>=i; j--) {
			//	System.out.println(i+"x"+j+"="+i*j+" ");
				System.out.printf("-");
			}for (int k=1; k<=i; k++) {
				System.out.printf("d");
			
			}for (int k=1; k<=i; k++) {
				System.out.printf("d");
			}for (int j=10; j>=i; j--) {
			//	System.out.println(i+"x"+j+"="+i*j+" ");
				System.out.printf("-");}
			
			
			System.out.println();
		
		
		*/
		
		
				

	}

}

