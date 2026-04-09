import java.util.*;
public class week705 {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a =0 , b =0 ;
		a = sc.nextInt();
		b = sc.nextInt();
		
		int code;
		if (a > 0) {
		    if (b > 0) code = 1; // 第一象限
		    else if (b < 0) code = 4; // 第四
		    else code = 0;
		} else if (a < 0) {
		    if (b > 0) code = 2;
		    else if (b < 0) code = 3;
		    else code = 0;
		} else code = 0;

		switch (code) {
		    case 1: System.out.println("第一象限"); break;
		    case 2: System.out.println("第二象限"); break;
		    case 3: System.out.println("第三象限"); break;
		    case 4: System.out.println("第四象限"); break;
		    default: System.out.println("錯誤！"); break;
		}

		
		

	}

}
