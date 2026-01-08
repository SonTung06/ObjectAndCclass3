package HomeWork.Ham;
import java.util.*;
public class BaiTap2 {
    static int maxSum(int[] a) {
        int sum = a[0], max = a[0];
        for (int i = 1; i < a.length; i++) {
            sum = Math.max(a[i], sum + a[i]);
            max = Math.max(max, sum);
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int[] a = new int[N];
            for (int i = 0; i < N; i++) a[i] = sc.nextInt();
            System.out.println(maxSum(a));
        }
    }
}