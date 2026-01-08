package HomeWork.Ham;
import java.util.*;
public class BaiTap10 {

    public static int Increasing(int[] A, int N) {
    	 int count = 0;
         for (int j = 1; j < N - 1; j++) {
             int left = 0;
             int right = 0;

             for (int i = 0; i < j; i++) {
                 if (A[i] < A[j]) {
                     left++;
                 }
             }
             for (int k = j + 1; k < N; k++) {
                 if (A[k] > A[j]) {
                     right++;
                 }
             }
             count += left * right;
         }
         return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T > 0) {
            int N = sc.nextInt();
            int[] A = new int[N];
            for (int i = 0; i < N; i++) {
                A[i] = sc.nextInt();
            }
            System.out.println(Increasing(A, N));
            T--;
        }
    }
}