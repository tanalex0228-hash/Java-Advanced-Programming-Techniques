import java.util.*;//指定匯入輸入函式所需要的套件包 (utility)
public class week201 {  //week2類別程式名稱，宣告（名為：week2的類別程式）
//public:安全等級程度沒有任何限制整個程式都可以呼叫
	
	public static void main(String[] args) {//main是程式名稱
		//名叫main的程式安全性完全公開;static;void不需要回傳任何值給程式本身
		//(String[] args)是程式的input
		Scanner sc = new Scanner(System.in);//宣告使用的輸入資料掃描器
		System.out.println("輸入上底（cm）:>");
		int a_long = sc.nextInt();
		System.out.println("輸入下底（cm）:>");
		int b_long = sc.nextInt();
		System.out.println("輸入梯形高（cm）:>");
		int c_high = sc.nextInt();
		double area ;
		area = (a_long + b_long) * c_high * (1.0/2.0) ;//資料類型很重要
		//所以因為area是定義為double所以要除以2.0而不能/2
		
		//除法運算如果被除數或是除數有小數的話會一直除下去
		//但是如果有整數的話就會只除到整數位
		//180/100=1;bmi=weight*1*1	-->	error
		//180/100.0=1.8;bmi=weight*1.8*1.8	-->correct
		//	只要把除數或是被除數變成小數就可以正常算出小數
		
		System.out.println("梯形面積 ＝" + area);
		
		
	
	}

}
