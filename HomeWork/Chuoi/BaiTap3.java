package HomeWork.Chuoi;
import java.util.*;

public class BaiTap3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String S = sc.nextLine();
		boolean check = false;
		for(int i=0; i<S.length();i++) {
			char c = S.charAt(i);
			if(c>='0' && c<='9' ) {
				check = true;
				break;
			}
		}
		if(check) {
			System.out.println("YES");
		}else {
			System.out.println("NO");
		}
			
		}
	}

