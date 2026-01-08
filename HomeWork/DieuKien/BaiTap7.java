package HomeWork.DieuKien;
import java.util.*;

public class BaiTap7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double x1 = 1- 2*Math.random();
		double y1 = 1- 2*Math.random();
		double x2 = 1- 2*Math.random();
		double y2 = 1- 2*Math.random();
		double A = Math.sqrt(Math.pow(x1,2) + Math.pow(y1,2));
		double B = Math.sqrt(Math.pow(x2,2) + Math.pow(y2,2));
		double plusAB = x1*x2 + y1*y2;
		int degrees = (int) Math.cos(plusAB/(A*B));
		System.out.println(x1);
		System.out.println(y1);
		System.out.println(x2);
		System.out.println(y2);
		System.out.println(A);
		System.out.println(B);
		System.out.println(degrees);
		
		
		

	}

}
