import java.util.Scanner;
public class week704 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	int [][][]vector= {
			
			{{   0,   0},{  20, 130},{  35, 155},{ 100, 250},{ 165, 350},{ 240, 460},{ 375, 665}},
			{{  40, 260},{   0,   0},{  20, 130},{  80, 220},{ 145, 320},{ 215, 425},{ 350, 625}},
			{{  70, 310},{  40, 260},{   0,   0},{  65, 200},{ 130, 295},{ 200, 400},{ 335, 605}},
			{{ 200, 500},{ 160, 440},{ 130, 400},{   0,   0},{  65, 200},{ 140, 310},{ 270, 505}},
			{{ 330, 700},{ 290, 640},{ 260, 590},{ 130, 400},{   0,   0},{  70, 205},{ 205, 410}}, 
			{{ 480, 920},{ 430, 850},{ 400, 800},{ 280, 620},{ 140, 410},{   0,   0},{ 135, 305}},
			{{ 750,1330},{ 700,1250},{ 670,1210},{ 540,1010},{ 410, 820},{ 270, 610},{   0,   0}}
			
			
			};
	
	
	System.out.println("請輸入上車站代號（0~6）");
	int on=sc.nextInt();
	System.out.println("請輸入下車站代號（0~6）");
	int off=sc.nextInt();
	System.out.println("請輸入倉等(0/1)");
	int level=sc.nextInt();
	System.out.println("請輸入票種（0/1）");
	int type=sc.nextInt();
	
	if(type == 0) {
		if(on>off)//
			System.out.print(vector[on][off][level]);
		else
			System.out.print(vector[off][on][level]);
	}else if(type == 1) {
		if(on>off)
			System.out.print(vector[off][on][level]);
		else
			System.out.print(vector[on][off][level]);
		
		
	}
	
	
	
	
	
	
	
	
	}

}
