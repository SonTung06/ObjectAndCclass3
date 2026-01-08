package HomeWork.DieuKien2;
import java.util.*;

public class BaiTap5 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        double a = sc.nextDouble();
	        double b = sc.nextDouble();
	        double c = sc.nextDouble();
	        if (a + b <= c || a + c <= b || b + c <= a) {
	            System.out.println("KHONG PHAI TAM GIAC");
	        } 
	        else if (a == b && b == c) {
	            System.out.println("TAM GIAC DEU");
	        } 
	        else if (a*a + b*b == c*c || a*a + c*c == b*b || b*b + c*c == a*a) {
	            if (a == b || a == c || b == c)
	                System.out.println("TAM GIAC VUONG CAN");
	            else
	                System.out.println("TAM GIAC VUONG");
	        } 
	        else if (a == b || a == c || b == c) {
	            System.out.println("TAM GIAC CAN");
	        } 
	        else {
	            System.out.println("TAM GIAC");
	        }
	 }
}
