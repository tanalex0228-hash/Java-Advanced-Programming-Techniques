import java.util.*;
public class week1303 {

	public static void main(String[] args) {
		boolean ok = false;
		int []ans = new int[4];
		while(!ok) {
			int a = ranInt(1000,9999);
			System.out.println(a);
			splitter(a,ans);
			for(int i=0;i<ans.length;i++) {
				System.out.println(ans[i]);
			}ok=checker(ans);
			System.out.println(ok);
		}
		int aa=0, bb=0;//計算玩家得到幾a幾b
		int[]guess = new int [4];
		Scanner sc = new Scanner(System.in);
		while(aa!=4) {
			System.out.println("請輸入一個四位數：");
			int a = sc.nextInt();
			splitter(a,guess);
		}

	}
	
	public static boolean checker (int [] ary) {
		boolean ok = true;
		for(int i =0 ; i<ary.length;i++) {
			for (int j=i+1;j<ary.length;j++) {
				if(ary[i]==ary[j])
					return(false);
			}
		}
	return(true);
	}
	
	public static void splitter(int a, int []ary) {
		for(int i=ary.length-1;i>=0;i--) {
			ary[i]=a%10;
			a/=10;
		}
	}
	public static int ranInt(int low , int up ) {
		return((int)(Math.random()*(up-low+1)+low));
	}

}
