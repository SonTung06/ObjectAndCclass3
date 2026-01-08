package HomeWork.LyThuyetSo;
import java.util.*;

public class BaiTap1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = 0;
            for (int i = 1; i < n; i++) {
                int a = i, b = n;
                while (b != 0) {
                    int r = a % b;
                    a = b;
                    b = r;
                }
                if (a == 1) k++;
            }
            boolean prime = k >= 2;
            for (int i = 2; i * i <= k && prime; i++) {
                if (k % i == 0) prime = false;
            }
            System.out.println(prime ? "YES" : "NO");
        }
	}
}
