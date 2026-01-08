package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap16 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int len = s.length(), p = 0;
            for (int i = 2; i * i <= len; i++)
                if (len % i == 0) {
                    System.out.println("NO");
                    p = -1;
                    break;
                }
            if (p == -1) continue;
            for (char c : s.toCharArray())
                if (c == '2' || c == '3' || c == '5' || c == '7')
                    p++;
            System.out.println(p * 2 > len ? "YES" : "NO");
        }
	}
}
