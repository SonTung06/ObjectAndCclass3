package HomeWork.DieuKien;
import java.util.*;
public class BaiTap8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double x = sc.nextDouble();
		int IP = (int)Math.round(x); 	
		double FP = x - IP;	
		double AFP = Math.abs(FP);	
		
		System.out.println(IP+" "+FP+" "+AFP);
		

	}

}
