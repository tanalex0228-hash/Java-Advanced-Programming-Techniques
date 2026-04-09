public class test_transformer {

    // 判斷是否為質數（使用 long）
    public static boolean isPrime(long n) {
        if (n < 2) return false;
        if (n == 2 || n == 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        for (long i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        long N = (long) Math.pow(2, 31); // 2^31
        
        long step = 4000; // 建議分段輸出，避免記憶體崩潰

        System.out.println("6k + 1 pattern (showing first few only):");
        for (long k = 1; k <= N; k++) {
            long num = 6 * k + 1;
            System.out.print(isPrime(num) ? "1 " : "0 ");
            if (k % step == 0) {
                System.out.println("\nReached k = " + k);
                break; // 測試時可先 break 避免爆機
            }
        }

        System.out.println("\n\n6k - 1 pattern (showing first few only):");
        for (long k = 1; k <= N; k++) {
            long num = 6 * k - 1;
            System.out.print(isPrime(num) ? "1 " : "0 ");
            if (k % step == 0) {
                System.out.println("\nReached k = " + k);
                break;
            }
        }
    }
}