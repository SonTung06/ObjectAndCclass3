package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap10 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int t = sc.nextInt();
	        while (t > 0) {
	            t--;
	            String s = sc.next();
	            int sum = 0;
	            for (int i = 0; i < s.length(); i++) {
	            	sum += s.charAt(i) - '0';
		            if (sum < 2) {
		                System.out.println("NO");
		                continue;
		            }
	            }
	            boolean ok = true;
	            for (int i = 2; i <= sum / 2; i++)
	                if (sum % i == 0) {
	                    ok = false;
	                    break;
	                }
	            System.out.println(ok ? "YES" : "NO");
	        }
	 }
}
