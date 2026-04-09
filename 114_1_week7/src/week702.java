import java.util.Scanner;
public class week702 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int[] sample1 = {1,2,3,4,5,6};
		int[][] sample2 = {
				{1,2},
				{3,4},
				{5,6},
		};
		
		for (int i=0;i<=2;i++) {
			for(int j=0 ;j<=1 ;j++) {
					System.out.print(sample2[i][j]);
					
			}System.out.println();
		}
		
		
		
		
		
		
		
		
		/*
		 * 
		int [][]ary = new int [9][9];
		for (int i =0 ; i<9 ; i++ ) {
			for(int j =0 ; j<9 ; j++ ) {
				ary[i][j]=i*j;
				System.out.println(ary[i][j]);
				
				}
				
			}
		}*/

	}

}
