public class week1101 {
	public static void main(String[] args) {
	int[]a = {1,2,3,4,5} ;
	change(a);//傳給副程式整個記憶體位置
	int ans = Max(a);
	System.out.println("The max is "+ans+".");
	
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
	
	
	

