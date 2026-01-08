package HomeWork.DieuKien;
import java.util.*;

public class BaiTap6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double n = sc.nextDouble();
		double x = Math.random()*n;
		double y = Math.random()*n;
		double khoangCach = Math.sqrt(Math.pow(x,2)+Math.pow(y,2));
		System.out.println(x);
		System.out.println(y);
		System.out.println(khoangCach);
		

	}

}
