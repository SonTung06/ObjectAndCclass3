package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            t--;
            String s = sc.next();
            int n = s.length();
            boolean ok = true;
            if (n % 2 == 0) {
            	ok = false;
            }
            else if (s.charAt(0) == s.charAt(1)) { 
            	ok = false;
            }
            else {
                char first = s.charAt(0);
                for (int i = 0; i < n; i += 2) {
                    if (s.charAt(i) != first) {
                        ok = false;
                        break;
                    }
            }
            }
            System.out.println(ok ? "YES" : "NO");
        }
	}
}
