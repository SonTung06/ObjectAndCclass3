package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap14 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            t--;
            String s = sc.next();
            long product = 1;
            int sum = 0;
            boolean hasOddDigit = false;
            for (int i = 0; i < s.length(); i++) {
                int d = s.charAt(i) - '0';
                if (i % 2 == 0) {
                    sum += d;
                } else {
                    if (d != 0) {
                        product *= d;
                        hasOddDigit = true;
                    }
                }
            }
            if (!hasOddDigit) product = 0;
            System.out.println(sum + " " + product);
        }
	}
}
