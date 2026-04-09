import java.util.*;
public class week1402 {

    public static void main(String[] args) {
        int[] a = new int[4];

        do {
            // 躑骰子
            for (int i = 0; i < 4; i++)
                a[i] = myRandom(1, 6);

            System.out.println("原始骰子：");
            for (int i = 0; i < 4; i++)
                System.out.print(a[i] + " ");
            System.out.println();

            mySort(a);

            System.out.println("排序後：");
            for (int i = 0; i < 4; i++)
                System.out.print(a[i] + " ");
            System.out.println();
            
            if (checker(a)) {//沒點
                System.out.println("一色無點，重丟！");
                System.out.println("--------------");
            }

        } while (checker(a)); // 沒點~繼續丟

        // 有點才會執行
        int point = calcPoint(a);
        System.out.println("有點！點數 = " + point);
    }
/*
    public static void bubble_Sort (int []aim_List){
    	
    	for(int i=0;i<aim_List.length;i++) {
    		for(int j=i+1;j<aim_List.length;j++) {
    			if(aim_List[j]>aim_List[i]) {
    				int temp = aim_List[i];
    				aim_List[i] =aim_List[j];
    				aim_List[j] = temp;
    			}
    		}
    	}
    }
    
*/

    public static void mySort(int[] a) {
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
    }

    public static int myRandom(int low, int up) {
        return (int) (Math.random() * (up - low + 1)) + low;
    }

    public static boolean checker(int[] ary) {
        // true  = 沒重複(false)
        // false = 有重複(true)
        for (int i = 0; i < ary.length; i++) {
            for (int j = i + 1; j < ary.length; j++) {
                if (ary[i] == ary[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    // ====== 點數計算 ======
    public static int calcPoint(int[] a) {
        
        if (a[0] == a[3]) {// 四顆一樣
            System.out.println("豹子！");
            return 0;
        }
        else if (a[0] == a[2] || a[1] == a[3]) {// 三顆一樣
            if (a[0] == a[2])
                return a[3];
            else
                return a[0];
        }
        if (a[0] == a[1])// 兩顆一樣
            return a[2] + a[3];
        if (a[1] == a[2])
            return a[0] + a[3];
        if (a[2] == a[3])
            return a[0] + a[1];

        return 0;
    }
}
