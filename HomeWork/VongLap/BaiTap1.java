package HomeWork.VongLap;
import java.util.*;
public class BaiTap1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		for(int i =1; i<=n;i+=2) {
			sum+=i;
		}
		System.out.println(sum);
	}

}
