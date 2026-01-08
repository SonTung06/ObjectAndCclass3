package HomeWork.Mang;
import java.util.*;
public class BaiTap10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        boolean ok = true;
        for (int i = 0; i < n / 2; i++) {
            if (s.charAt(i) != s.charAt(n - 1 - i)) {
                ok = false;
            }
        }
        System.out.print(ok ? "YES" : "NO");
    }
}
