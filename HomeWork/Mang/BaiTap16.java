package HomeWork.Mang;
import java.util.*;
public class BaiTap16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += s.charAt(i) - '0';
        }
        int c = 0;
        boolean ok = false;
        for (int i = 0; i < n; i++) {
            c += s.charAt(i) - '0';
            if (c * 2 == sum) {
                ok = true;
            }
        }
        System.out.print(ok ? "YES" : "NO");
    }
}