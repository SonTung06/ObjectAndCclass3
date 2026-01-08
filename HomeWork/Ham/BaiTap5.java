package HomeWork.Ham;
import java.util.*;
public class BaiTap5 {
	public static boolean Prime(int X) {
		if(X<2) {
			return false;
		}
		for(int i=2;i<=Math.sqrt(X);i++) {
			if(X%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		while(T>0) {
			int N = sc.nextInt();
			int[] A = new int[N];
			for(int i=0;i<N;i++) {
				A[i] = sc.nextInt();
			}
			for(int i=0;i<N;i++) {
				if(Prime(A[i])) {
					System.out.print(A[i]+" ");
				}
			}
			System.out.println();
			for(int i=0;i<N;i++) {
				if(A[i]%2==0 && !Prime(A[i])) {
					System.out.print(A[i]+" ");
				}
			}
			System.out.println();
			for(int i=0;i<N;i++) {
				if(A[i]%2!=0 && !Prime(A[i])) {
					System.out.print(A[i]+" ");
				}
			}
			System.out.println();
			T--;
		}
	}
}
