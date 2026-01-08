package HomeWork.Ham;
import java.util.*;
public class BaiTap1 {
	public static int Dem(int[] S) {
		int count = 1;
		int max  = S[0];
		for(int i = 1; i<S.length;i++) {
			if(S[i]>max) {
				max = S[i];
				count++;
			}
		}
		return count;
	}
	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int T = sc.nextInt();
			while(T >0) {
				int N = sc.nextInt();
				int[] A = new int[N];
				for(int i=0;i<N;i++) {
					A[i] = sc.nextInt();
				}
				System.out.println(Dem(A));
				T--;
			}
	}
}
