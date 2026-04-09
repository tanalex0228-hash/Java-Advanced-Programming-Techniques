

/*
import java.util.*;
import java.util.Collections;
import java.util.Random;

 
public class week4{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int i,p,periods,w,total = 0;
		double r = 0;
		
		System.out.println("請輸入本金");
		p = sc.nextInt();
		
		System.out.println("利率");
		r = sc.nextDouble();
		
		System.out.println("請輸入期數");
		periods = sc.nextInt();
		
		System.out.println("單例=0複利=1");
		w = sc.nextInt();
		
		if (w==0) {
			System.out.println("本金"+p);
			System.out.println("利率"+r);
			System.out.println("期數"+ periods);
			System.out.println("單利");
			
			for (i=0; i<periods; i++) {
				total+=(p*r);
			
			}
			total += p;
			System.out.println("tatal = "+ total);
			
		}else if (w==1) {
			
			System.out.println("本金"+p);
			System.out.println("利率"+r);
			System.out.println("期數"+ periods);
			System.out.println("複利");
			total=p;
			
			for (i=0; i<periods; i++) {
				total*=(1+r);
				
			}
			System.out.println("total = "+total);
			
			
		}else {
			System.out.println("fault");
			
		}
	
		
	}
	
}
	
*/


/* 
 * 
 int i;

for (i=100 ; i>0 ; i-=1) {
	
	System.out.println(i);
	
}





int a,n,r,sum=0;

System.out.println("a");
a=sc.nextInt();
System.out.println("n");
n=sc.nextInt();
System.out.println("r");
r=sc.nextInt();

int i;
for (i=0;i<=n;i++) {


a*=r;

System.out.println(a);
}
*/








import java.util.*;
public class week401 {
	
	static ArrayList<Integer> givinglist1 = new ArrayList<>();
	static ArrayList<Integer> givinglist2 = new ArrayList<>();
	
	
	public static void listCreat() {
		Random rand = new Random();
		
		for (int i = 0; i<41 ;i++) {
			int x = rand.nextInt(101);
			int y = rand.nextInt(101);
			givinglist1.add(x);
			givinglist2.add(y);	
		}
		
		Collections.sort(givinglist1);
		Collections.sort(givinglist2);
		
		System.out.println("List1 : " + givinglist1);
		System.out.println("List2 : " + givinglist2);	
	}
	
	
	
	
	
	
	public static double[] mean(){
		double sumx = 0, sumy = 0;
	
	double mean1 = sumx / givinglist1.size();
	double mean2 = sumy / givinglist2.size();
	
	return new double[] {mean1, mean2};	
}
	
	
	public static double[] simpleVariance(double mean1, double mean2) {
		
		double Sxx = 0, Syy = 0;
		
		for (int i = 0; i< givinglist1.size() ; i++) {
			Sxx += Math.pow(givinglist1.get(i) - mean1,2) ;
			Syy += Math.pow(givinglist2.get(i) - mean2,2);
		}
		
		double Sx = Math.sqrt(Sxx/(givinglist1.size() - 1));
		double Sy = Math.sqrt(Syy/(givinglist2.size() - 1));
		
		System.out.println("samplevariance x = " + Sx);
		System.out.println("samplevariance y = " + Sy);
		
		return new double[] {Sx, Sy, Sxx, Syy};
		}
	
	
	
	public static double[] covariance(double mean1, double mean2) {
		double Sxy = 0;
		
		for (int i = 0; i < givinglist1.size(); i++) {
			Sxy += (givinglist1.get(i)- mean1 ) * (givinglist2.get(i) - mean2 );
			
		}
		
		double Sxyn = Sxy / (givinglist1.size() - 1);
		
		System.out.println("cov = " + Sxyn);
		
		return new double[] {Sxy , Sxyn};
	}
	
	
	public static double relationcoefficient(double Sxyn, double Sx, double Sy) {
		double r = Sxyn / (Sx * Sy);
		System.out.println("r = " + r);
		return r;
	}
	
	
	public static void main(String[] args) {
		listCreat();
		double[] means = mean();
		double mean1 = means[0] , mean2 = means[1];
		
		
		double[] vars = simpleVariance(mean1, mean2);
		double Sx = vars[0], Sy = vars[1];
		
		double[] covs = covariance(mean1, mean2);
		double Sxyn = covs[1];
		
		double r = relationcoefficient(Sxyn, Sx, Sy);		
	}
	
}

	
	
	
	/*




public class week4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("請輸入性別（）1=male,0=femail :> ");
		
		
		
		
		*/
		
		
		/*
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
		
		*/
		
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
		
		
		
		
		
		
		



