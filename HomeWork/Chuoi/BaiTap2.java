package HomeWork.Chuoi;
import java.util.*;

public class BaiTap2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String S = sc.nextLine();
		int count =0;
		for(int i=0;i<S.length();i++) {
		   if(Character.isUpperCase(S.charAt(i))) {
			   count++;
			   
		   }
		}
		System.out.println(count);
	}
}
