package HomeWork.VongLap;
import java.util.*;

public class BaiTap11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long temp = n;

        int countDigit = String.valueOf(n).length();
        long sum = 0;

        while (temp > 0) {
            long digit = temp % 10;
            sum += Math.pow(digit, countDigit);
            temp /= 10;
        }

        if (sum == n) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
		

	}

}
