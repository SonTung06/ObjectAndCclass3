package HomeWork.Mang;
import java.util.*;
public class BaiTap8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        int max = -1;
        int second = -1;
        for (int i = 0; i < n; i++) {
            int x = s.charAt(i) - '0';
            if (x > max) {
                second = max;
                max = x;
            } else if (x < max && x > second) {
                second = x;
            }
        }
        System.out.print(second);
    }
}