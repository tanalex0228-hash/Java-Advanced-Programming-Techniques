public class week1102 {
	public static void main(String[] args) {
	int[]a = {1,2,3,4,5} ;
	change(a);//傳給副程式整個記憶體位置
	list(a);//呼叫副程式
	int ans = Max(a);//呼叫最大值
	System.out.println("The max is "+ans+".");
	}
	
	public static void list(int[]c) {
		System.out.print("{"+c[0]);//印出第一位＋印完不換行
		for(int i=1;i<c.length;i++) {
			System.out.print(","+c[i]);//從第二項開始印
		}System.out.println("}");
	}
	
	public static int Max(int[]b) {
		int m=b[0];
		for(int i=1;i<b.length;i++) {
			if (m<b[i])
				m=b[i];
		}
		return(m);
	}
	
	public static void change(int[]a) {
		for(int i=0;i<a.length;i++){
			a[i]*=3;
			}
		}
	}
	
	
	

