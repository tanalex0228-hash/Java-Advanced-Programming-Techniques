import java.util.*;
public class week1400 {

	public static void main(String[] args) {
		int[]a = new int[4];
		int[]g = new int[4];
		int guess , aa=0 , bb=0 ,ans ;
		
		do {	
			ans=myRandom(1000,9999);
			System.out.println();
			splitter(ans,a);
			for(int i =0;i<a.length;i++) {
				System.out.println(a[i]);
			}
		}
			while(!checker(a));
		
			Scanner sc = new Scanner(System.in);

			do {//為啥不能再回圈裡才宣告aa,bb？
				//因為這樣while的結束條件會呼叫到未宣告的變數
				aa=0;
				bb=0;//要將aa,bb歸零～不然會累積＆累加
				do {
				System.out.println("請輸入四位數字");
				guess = sc.nextInt();
				splitter(guess,g);
				}while(!checker(g)||guess<1000||guess>9999);{
					//三者防笨條件如果任意成立就會breakdown_backforward
					for(int i=0;i<a.length;i++) {
						for(int j=0;j<g.length;j++) {
							if(a[i]==g[j]) {
								if(i==j) {
									aa++;
								}else {
									bb++;
								}
							}
						}
					}
				}
			System.out.println("您猜到的數字是");
			System.out.println(aa+"a"+bb+"b");
		}
		while(aa!=4);
	}
	
	public static int myRandom(int low, int up) {
		return((int)(Math.random()*(up-low+1)));
	}
	
	public static void splitter(int a, int[] ary) {
		for(int i=ary.length-1;i>=0;i--) {
			ary[i]=a%10;
			a/=10;
		}
	}
	
	public static boolean checker(int[]ary) {//透過雙指標檢查是否有重複數字
											//由前往後檢查
		for(int i=0;i<ary.length;i++) {
			for(int j=i+1;j<ary.length;j++) {
				if( ary[i]==ary[j] ){
					return (false);
				}
			}
		}return(true);
		
	}
	
}
