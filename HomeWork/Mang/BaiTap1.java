package HomeWork.Mang;
import java.util.*;
public class BaiTap1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] number =  new int[n];
		int sum = 0;
		for(int i=0;i<n;i++) {
			number[i] = sc.nextInt();
			sum += number[i];
		}
		System.out.println(sum);
	}
}
