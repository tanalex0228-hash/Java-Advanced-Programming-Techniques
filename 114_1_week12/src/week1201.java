public class week1201 {

	public static void main(String[] args) {
		int [] a = {10,20,30,40,50,60,70,80,90,100};
		list(a);
		reverse(a);
		list(a);
	}
	
	
	public static void reverse(int [] a) {
		int [] b = new int[a.length];
		for (int i=0;i<a.length;i++)
			b[a.length-i-1]=a[i];
		for (int i=0;i<a.length;i++)
			a[i]=b[i];
	}

	
	public static void list(int [] a) {
		System.out.print("{"+a[0]);
		for(int i=1 ; i<a.length ; i++)
			System.out.print(","+a[i]);
		System.out.println("}");
	}

}
