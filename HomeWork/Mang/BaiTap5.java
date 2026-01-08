package HomeWork.Mang;
import java.util.*;
public class BaiTap5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        boolean ok = true;
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) < s.charAt(i - 1)) {
                ok = false;
            }
        }
        System.out.print(ok ? "YES" : "NO");
    }
}