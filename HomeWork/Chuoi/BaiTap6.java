package HomeWork.Chuoi;
import java.util.*;
public class BaiTap6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String S = sc.nextLine().trim();
		if(S.isEmpty()) {
			System.out.println(0);
		} else {
			String[] words = S.split("\\s+");
            System.out.println(words.length);
		}

	}

}
