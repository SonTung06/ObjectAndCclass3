package HomeWork.DieuKien2;
import java.util.*;

public class BaiTap9 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        long a = sc.nextLong();
        long b = sc.nextLong();

        long tien;

        if (b < 2 * a) {
            tien = (n / 2) * b + (n % 2) * a;
        } else {
            tien = n * a;
        }

        System.out.println(tien);
	}
}
