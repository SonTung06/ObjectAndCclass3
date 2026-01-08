package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            t--;
            int n = sc.nextInt();
            double s = 0;
            if (n % 2 == 1) {
                for (int i = 1; i <= n; i += 2)
                    s += 1.0 / i;
            } else {
                for (int i = 2; i <= n; i += 2)
                    s += 1.0 / i;
            }
            System.out.printf("%.6f\n", s);
        }
	}
}
