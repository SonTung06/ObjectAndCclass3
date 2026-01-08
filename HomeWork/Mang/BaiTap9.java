package HomeWork.Mang;
import java.util.*;
public class BaiTap9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int x = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) - '0' != x) {
                System.out.print(s.charAt(i));
            }
        }
    }
}