package HomeWork.VongLap;
import java.util.*;

public class BaiTap10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int step=0;
		for(;n!=1;step++) {
			if(n%2==0) {
				n/=2;
			}
			else {
				n=3*n +1;
			}
		}
		System.out.println(step);
		
	}
}
