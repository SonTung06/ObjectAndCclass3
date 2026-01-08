package HomeWork.DieuKien;
import java.util.*;

public class BaiTap2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		short R = sc.nextShort();
		short G = sc.nextShort();
		short B = sc.nextShort();
		double Gray = 0.299*R + 0.587*G + 0.114*B;
		System.out.println(Gray);
			
		
	}

}
