package HomeWork.Chuoi;
import java.util.*;

public class BaiTap1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		String count = "";
		for(int i = s.length()-1;i>=0;i--) {
		    count+= s.charAt(i);
			
		}
		if(count.equals(s)) {
			System.out.println("YES");
			
		} else {
			System.out.println("NO");
		}
	}

}
