package HomeWork.Chuoi;
import java.util.*;
public class BaiTap11 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String A = sc.nextLine();
		boolean check = true;
		for(int i=0; i<A.length()-1;i++) {
			if (A.charAt(i) == A.charAt(i+1)) {
				check = false;
				break;
			}
		}
		if(check) {
			System.out.println("Yes");
		} else {
			System.out.println("No");
		}
	}

}
