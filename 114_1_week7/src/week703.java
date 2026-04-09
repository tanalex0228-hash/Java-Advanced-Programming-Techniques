import java.util.*;
public class week703 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	int [][]vector= {
			
			{  0, 20, 35,100,165,240,375},
			{ 40,  0, 20, 80,145,215,350},
			{ 70, 40,  0, 65,130,200,335},
			{200,160,130,  0, 65,140,270},
			{330,290,260,130,  0, 70,205},
			{480,430,400,280,140,  0,135},
			{750,700,670,540,410,270,  0}
			
	};
	
	
	System.out.println("請輸入上車站代號（0~6）");
	int on=sc.nextInt();
	System.out.println("請輸入下車站代號（0~6）");
	int off=sc.nextInt();
	System.out.println("請輸入票種（0/1）");
	int type=sc.nextInt();
	
	if(type == 0) {
		if(on>off)//
			System.out.print(vector[on][off]);
		else
			System.out.print(vector[off][on]);
	}else if(type == 1) {
		if(on>off)
			System.out.print(vector[off][on]);
		else
			System.out.print(vector[on][off]);
		
		
	}

	
	
	
	
	
	
	
	
	}

}
