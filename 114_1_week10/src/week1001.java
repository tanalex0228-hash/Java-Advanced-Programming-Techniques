import java.util.Scanner;
public class week1001 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入身高");
		int height = sc.nextInt();
		System.out.println("請輸入體重");
		int weight = sc.nextInt();
		double result = bmi(height,weight);
		System.out.println("BMI="+result);
	}
	
	public static double bmi(int height, int weight) {
		
		return(weight/((height/100.0)*(height/100.0)));
		}
		
	
	}


