package HomeWork.Ham;
import java.util.*;
public class BaiTap3 {
	static int demCap(int[] a) {
        int n = a.length, count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] < a[j] && (a[i] + a[j]) % 2 == 0) {
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int[] a = new int[N];
            for (int i = 0; i < N; i++) a[i] = sc.nextInt();
            System.out.println(demCap(a));
        }
    }
}

