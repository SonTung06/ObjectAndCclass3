package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            t--;
            long n = sc.nextLong();
            int last = (int)(n % 100);
            while (n >= 100) n /= 10;
            int first = (int)n;
            System.out.println(first == last ? "YES" : "NO");
        }
	}
}
