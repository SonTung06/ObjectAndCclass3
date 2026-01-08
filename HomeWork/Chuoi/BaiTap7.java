package HomeWork.Chuoi;
import java.util.*;
public class BaiTap7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String S = sc.nextLine().trim().toLowerCase();
		String[] word = S.split("//s+");
		String count = "";
		for(String w:word) {
			count+= Character.toUpperCase(w.charAt(0))
					+ w.substring(1)
					+" ";			     
		}	
		System.out.println(count.trim());

	}

}
