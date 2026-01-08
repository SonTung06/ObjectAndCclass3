package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            t--;
            String s = sc.next();
            int sum = 0;
            for (int i = 0; i < s.length(); i++)
                sum += s.charAt(i) - '0';
            int x = sum;
            int rev = 0;
            while (x > 0) {
                rev = rev * 10 + x % 10;
                x /= 10;
            }
            System.out.println(sum >= 10 && sum == rev ? "YES" : "NO");
        }
	}
}
