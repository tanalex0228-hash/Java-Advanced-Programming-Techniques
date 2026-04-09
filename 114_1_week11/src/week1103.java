public class week1103 {
	public static void main(String[] args) {
	int[]a = {1,2,3,4,5} ;
	change(a);//傳給副程式整個記憶體位置
	//list(a);//呼叫副程式
	//System.out.println(pop(a));
	//list(a);
	Reverse(a);
	list(a);
	}
	
	
	public static void Reverse(int[]e) {
		int[]k = new int[e.length];
		for (int j=0;j<e.length;j++) {
			k[j]=e[e.length-1-j];
		}
		for (int i=0;i<e.length;i++) {
			e[i]=k[i];
		}
		
		
	}
	
	public static int pop(int[]d){
		int p=d[0];
		for(int i=1;i<d.length;i++) {
			d[i-1]=d[i];//把從第二位開始之後的東西往前移一格
		}d[d.length-1]=0;//後面的空位要宣告為0
		return(p);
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
			a[i]*=2;
			}
		}
	}
	
	
	

