package HomeWork.DieuKien;
import java.util.*;

public class BaiTap9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			double x = sc.nextDouble();
		double Vnd = x*23150;
		long floor = (long)Math.floor(Vnd);
		long ceil = (long)Math.ceil(Vnd);
		long round = (long)Math.round(Vnd);
		System.out.println(floor+" "+ceil+" "+round);
				
	}

}
