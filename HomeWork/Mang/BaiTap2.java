package HomeWork.Mang;
import java.util.*;
public class BaiTap2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] Mang = new int[n];
		for(int i=0;i<n;i++) {
			Mang[i] = sc.nextInt();
		}
		int max = Mang[0];
		for(int i=0;i<n;i++) {
			if(Mang[i]>max) {
				max = Mang[i];
			}
		}
		System.out.println(max);
	}
	

}
