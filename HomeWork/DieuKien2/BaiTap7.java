package HomeWork.DieuKien2;
import java.util.*;

public class BaiTap7 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d = sc.nextInt();
        int m = sc.nextInt();
        int y = sc.nextInt();
        int maxDay;
        if (m == 2) {
            if ((y % 400 == 0) || (y % 4 == 0 && y % 100 != 0))
                maxDay = 29;
            else
                maxDay = 28;
        } 
        else if (m == 1 || m == 3 || m == 5 || m == 7 || m == 8 || m == 10 || m == 12) {
            maxDay = 31;
        } 
        else {
            maxDay = 30;
        }
        d++;
        if (d >= maxDay) {
            d = 1;
            m++;
        }
        if (m >= 12) {
            m = 1;
            y++;
        }
        System.out.printf(d+"/"+m+"/"+y);
    }
}