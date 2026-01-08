package HomeWork.DieuKien2;
import java.util.*;

public class BaiTap10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int tinChi = sc.nextInt();
		double GPA = sc.nextDouble();
		String major = sc.next();
		String hasDebt = sc.next();
		int Total = 0;
		int amount = 0;
		if(tinChi>=1 && tinChi<=10) {
			amount=800000;
			Total=amount*tinChi;
		}
		else if(tinChi>=11 && tinChi<=18) {
			amount=900000;
			Total = amount*tinChi;
		}
		else if(tinChi>18 && tinChi<30) {
			amount=1000000;
			Total = amount*tinChi;
		}
		else {
			System.out.println("INVALID");
		}
		int discount = 0;
		if(hasDebt.equals("NO")) {
			if(GPA>=8.0) {
				 discount+=Total*10/100;
			}
			if(major.equals("CNTT")) {
				 discount+=Total*5/100;
			}
		}
		System.out.println(Total-discount);
		
		

	}

}
