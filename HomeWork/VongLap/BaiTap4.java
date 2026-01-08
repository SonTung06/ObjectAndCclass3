package HomeWork.VongLap;
import java.util.*;

public class BaiTap4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		for(int i = 1;i<=(n/2);i++) {
			if(n%i==0) {
				sum+=i;
			}
		}
		String ketQua = (sum==n)?"YES":"NO";
		System.out.println(ketQua);
	}

}
