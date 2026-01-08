package HomeWork.DieuKien2;
import java.util.*;
public class BaiTap8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        String kv = sc.next();
        int dt = sc.nextInt();
        double toan = sc.nextDouble();
        double ly = sc.nextDouble();
        double hoa = sc.nextDouble();

        double diemKV = 0;
        double diemDT = 0;

        if (kv.equals("A")) diemKV = 2;
        else if (kv.equals("B")) diemKV = 1;
        else if (kv.equals("C")) diemKV = 0.5;
        else diemKV = 0;

        if (dt == 1) diemDT = 2.5;
        else if (dt == 2) diemDT = 1.5;
        else if (dt == 3) diemDT = 1;
        else diemDT = 0;

        double tong = toan + ly + hoa + diemKV + diemDT;
        
        if (toan < 1 || ly < 1 || hoa < 1) {
            System.out.println("Rớt vì có điểm liệt");
        }
        else if (tong > 20) {
            System.out.println("Đậu");
        }
        else {
            System.out.println("Rớt");
        }
	}

}
