package HomeWork.VongLap;
import java.util.*;

public class BaiTap3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		for(int i=n;i>0;i/=10) {
			int So=i%10;
			int giaiThua = 1;
			for(int j=1;j<=So;j++) {
				giaiThua *= j; 
			}
			sum+=giaiThua;
		}
		String Ketqua = (sum==n) ? "YES":"NO";
		System.out.println(Ketqua);

	}

}
