package HomeWork.Mang;
import java.util.*;
public class BaiTap6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int p = 0;
        int h =0;
        int z=0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x > 0) {
                p++;
            } else if (x < 0) {
                h++;
            } else {
                z++;
            }
        }
        System.out.print(p + "" + h + "" + z);
    }
}