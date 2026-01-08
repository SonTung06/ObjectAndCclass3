package HomeWork.DieuKien2;
import java.util.*;

public class BaiTap4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		 int a = sc.nextInt();
	     int b = sc.nextInt();
	     int c = sc.nextInt();

	     int max = a;
	     if (b > max) {
	         max = b;
        }
	     if (c > max) {
	         max = c;
      }
	     System.out.println("MAX = " + max);
	}

}
