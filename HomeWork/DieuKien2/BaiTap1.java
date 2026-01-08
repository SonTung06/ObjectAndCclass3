package HomeWork.DieuKien2;
import java.util.*;

public class BaiTap1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int nam = sc.nextInt();
		if (nam %4 ==0 && nam %100!=0){
            System.out.println("YES");
        }
        else if (nam %400==0){
            System.out.println("YES");
        }
        else {
            System.out.println("NO ");
        }

	}

}
