package HomeWork.DieuKien2;
import java.util.*;


public class BaiTap3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		  double a = sc.nextDouble();
	        double b = sc.nextDouble();
	        if (a == 0) {
	            if (b == 0) {
	                System.out.println("VO SO NGHIEM");
	            } else {
	                System.out.println("VO NGHIEM");
	            }
	        } 
	        else {
	            double x = -b / a;
	            System.out.printf("%.2f", x);
	        }
	}

}
