package HomeWork.LyThuyetSo;
import java.util.*;
public class BaiTap4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t > 0) {
            t--;
            String s = sc.next();
            System.out.println(s.endsWith("86") ? "YES" : "NO");
	}
    
	}
}
