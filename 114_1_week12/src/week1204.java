import java.util.Scanner;

public class week1204 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("請輸入資料數量：");
        int n = sc.nextInt();

        int[] array = new int[n];

        // 讀取使用者輸入
        for (int i = 0; i < n; i++) {
            System.out.println("Please input #" + (i + 1) + " integer:");
            array[i] = sc.nextInt();
        }

        // 初始 GCD / LCM 從第一個數開始
        int gcdAns = array[0];
        int lcmAns = array[0];

        // 從第二個開始一路算到最後
        for (int i = 1; i < n; i++) {
            gcdAns = gcd(gcdAns, array[i]);
            lcmAns = lcm(lcmAns, array[i]);
        }

        System.out.println("GCD of data array = " + gcdAns);
        System.out.println("LCM of data array = " + lcmAns);

        sc.close();
    }

    // 最大公因數 
    public static int gcd(int a, int b) {
        if (b == 0)
            return a;
        return gcd(b, a % b);
    }

    // 最小公倍數
    public static int lcm(int a, int b) {
        return Math.abs(a * b) / gcd(a, b);
    }
}
