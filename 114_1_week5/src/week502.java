import java.util.Scanner;
public class week502 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in );

		System.out.println(1);
		System.out.println(1);
		
		int current = 0 , pre1 = 0 , pre2 = 0 ;
		
		
		System.out.println("請輸入a");
		int a ;
		a = sc.nextInt();
		
		for (int i=1;i<=a;i++) {
			
			if (i==1) {
				System.out.println("F(1)=1");
				
				
			}else if(i==2) {
				System.out.println("F(2)=1");
				pre1=1;//為下一輪的“前一項”
				pre2=1;//為下一輪的“前兩項”
					
			}else {
				current = pre1 + pre2;
				System.out.println("F("+i+")="+current);
				
				pre2=pre1;
				pre1=current;
			}
					
		}
	}		
}

