package HomeWork.DieuKien2;
import java.util.*;

public class BaiTap2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double x = sc.nextDouble();
        if (x > 9.0) {
            System.out.println("XUAT SAC");
        } else if (x > 8.0 && x < 9.0) {
            System.out.println("GIOI");
        } else if (x > 7.0 && x < 8.0) {
            System.out.println("KHA");
        } else if (x >= 5.0 && x < 7.0) {
            System.out.println("TRUNG BINH");
        } else {
            System.out.println("YEU");
        }
	}

}
