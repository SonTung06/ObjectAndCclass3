package HomeWork.Chuoi;
import java.util.*;
public class BaiTap9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String S = sc.nextLine().trim();
		String[] word = S.split("\\s+");
		for(int i= word.length-1; i>=0;i-- ) {
			System.out.print(word[i]+" ");
		}
		

	}

}
