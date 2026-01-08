package HomeWork.Chuoi;
import java.util.*;
public class BapTap10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
        String t = s + s;
        System.out.print(t.substring(1, t.length() - 1).contains(s) ? "YES" : "NO");
		

	}

}
