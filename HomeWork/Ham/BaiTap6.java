package HomeWork.Ham;
import java.util.*;
public class BaiTap6 {
    public static int countAppear(int[] A, int N, int x) {
        int count = 0;
        for (int i = 0; i < N; i++) {
            if (A[i] == x) {
                count++;
            }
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
            int thongTri = -1;
            for (int i = 0; i < N; i++) {
                int c = countAppear(A, N, A[i]);
                if (c > N - c) {
                    thongTri = A[i];
                    break;
                }
            }
            System.out.println(thongTri);
            T--;
        }
    }
}
