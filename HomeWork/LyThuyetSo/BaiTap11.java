package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            t--;
            String s = sc.next();
            int product = 1;
            boolean hasDigit = false;
            for (int i = 0; i < s.length(); i++) {
                int d = s.charAt(i) - '0';
                if (d != 0) {
                    product *= d;
                    hasDigit = true;
                }
            }
            System.out.println(hasDigit ? product : 0);
        }
	}
}
