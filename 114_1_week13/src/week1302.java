import java.util.Scanner;
public class week1302 {

	public static void main(String[] args) {
		int  ans = ranInt(1,100);
		System.out.println("magicnumber= "+ans);
		int guess, lower=1, upper=100 ;
		boolean bingo = false;
		Scanner sc = new Scanner(System.in);
		
		while (!bingo) {//只要沒猜中，迴圈就要繼續跑
			System.out.println("請輸入介於 "+lower+" 到 "+upper+" 之間的數字");
			guess = sc.nextInt();
			if(guess<upper & guess>lower) {
			
			if (guess==ans)
				bingo=true;//猜中了就直接宣告true程式下一圈就不會繼續了
			else {//如果沒猜中，要調整上下界，要比較大小（要跟ans比較）
				if(guess>ans)
					upper=guess;
				else 
					lower=guess;
				}
			}else {
				System.out.println("去你媽逼");
				}
			}
		System.out.println("BooM!!");
		}

	public static int ranInt(int low , int up ) {
		return((int)(Math.random()*(up-low+1)+low));
	}

}
