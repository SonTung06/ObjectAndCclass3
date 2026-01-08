package HomeWork.VongLap;
import java.util.*;

public class BaiTap8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		long n = sc.nextInt();
		boolean kiemTra = false;
		for(int i=(int)n;i>0;i/=10) {
			if(n%10==i/10) {
				kiemTra = true;
			}
			
		}
		if(kiemTra) {
			System.out.println("YES");
		}
		else {
			System.out.println("NO");
		}

	}

}
