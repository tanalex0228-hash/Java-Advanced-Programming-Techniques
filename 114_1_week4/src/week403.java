import java.util.*;
public class week403 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("請輸入性別（）1=male,0=femail :> ");
		
		
		
		
	
		
		
		int sex=sc.nextInt();
		switch(sex) {
		//要走哪一個case，switch 要搭配 break一起使用才會停止
		//default（所有case都列舉完），都不符合才會走default 
			case 0 ://case後面是觸發條件
				System.out.println("女的");
				break;
			case 1://switch case要列舉整數，條件只能是整數
				System.out.println("男的");
				break;
			default://拿掉break就會一定在最後執行default
				System.out.println("FAULT");
		//當你完成前面的條件後，後面還是會有執行的情境
		//舉例：分數高的有獎勵）（過關條件高的）先領完
		//剩下大家都有參加講～這樣就不用每一個case列舉所有獎勵
				
		}
		
	}
}
		
		
		/*
		System.out.println("請輸入身高");
		int height=sc.nextInt();
		
		System.out.println("請輸入體重");
		int weight=sc.nextInt();
		
		
		double bmi=weight/(Math.pow((height/100.0),2));
		System.out.println("BMI = " + bmi);
		
		if(bmi<19)
			System.out.println("過輕");
		else if (bmi<24)
			System.out.println("標準");
		else
			System.out.println("過重");
		*/
		
		
		
		
		
		
		



