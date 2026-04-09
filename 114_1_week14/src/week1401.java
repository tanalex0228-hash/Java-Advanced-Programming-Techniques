import java.util.*;
public class week1401 {

	public static void main(String[] args) {
		int[]a=new int[4];
		
		do {
			for(int i=0;i<4;i++)
				a[i]=myRandom(1,6);
			for(int i=0;i<4;i++) {
				System.out.println(a[i]);
				}
			mySort(a);
			System.out.println("===After sort===");
			for(int i=0;i<4;i++) {
				System.out.println(a[i]);
				}		
			}while(checker(a));
		}
	
	public static void mySort(int[]a) {
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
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
