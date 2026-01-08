package HomeWork.VongLap;
import java.util.*;

public class BaiTap5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int Bang = 0;
		int Tich = 1;
		for(int i =1; i<=10;i++) {
			Bang = 0;
			Bang = n*i;
			System.out.println(Bang);
		}
		
	}

}
