package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            t--;
            String s = sc.next();
            boolean ok = true;
            char a = s.charAt(0);
            char b = s.charAt(1);
            if (a == b) ok = false;
            for (int i = 0; i < s.length(); i++) {
                if ((i % 2 == 0 && s.charAt(i) != a) ||
                    (i % 2 == 1 && s.charAt(i) != b)) {
                    ok = false;
                    break;
                }
            }
            System.out.println(ok ? "YES" : "NO");
        }
	}
}
