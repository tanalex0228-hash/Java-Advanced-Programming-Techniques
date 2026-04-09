import java.util.*;
public class week1304 {
	

    public static void main(String[] args) {
        boolean ok = false;
        int[] ans = new int[4];

        // 產生不重複的四位數
        while (!ok) {
            int a = ranInt(1000, 9999);
            System.out.println(a);
            splitter(a, ans);
            ok = checker(ans);
        }
        

        Scanner sc = new Scanner(System.in);
        int[] guess = new int[4];
        int aa = 0, bb = 0;

        while (aa != 4) {
            System.out.println("請輸入一個四位數：");
            int g = sc.nextInt();
            splitter(g, guess);

            int[] result = countAB(ans, guess);
            aa = result[0];
            bb = result[1];

            System.out.println(aa + "A" + bb + "B");
        }

        System.out.println("恭喜你答對了！");
    }

    // 計算 A & B
    public static int[] countAB(int[] ans, int[] guess) {
        int A = 0, B = 0;

        // 計算 A
        for (int i = 0; i < 4; i++) {
            if (ans[i] == guess[i]) {
                A++;
                
            }
            
        }
        
        

        // 計算 B
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i != j && ans[i] == guess[j]) {
                    B++;
                }
                
            }
            
        }

        return new int[]{A, B};
        
    }
    
    

    public static boolean checker(int[] ary) {
        for (int i = 0; i < ary.length; i++) {
            for (int j = i + 1; j < ary.length; j++) {
                if (ary[i] == ary[j])
                    return false;
            }
            
        }
        
        return true;
    }
    

    public static void splitter(int a, int[] ary) {
        for (int i = ary.length - 1; i >= 0; i--) {
            ary[i] = a % 10;
            a /= 10;
        }
        
    }
    
    

    public static int ranInt(int low, int up) {
        return ((int) (Math.random() * (up - low + 1) + low));
    }
    
    public static void answerprinter(int[] args) {
    	
    	
    }
    
}

