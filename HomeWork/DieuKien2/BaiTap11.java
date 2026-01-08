package HomeWork.DieuKien2;
import java.util.*;

public class BaiTap11 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int amount = sc.nextInt();
	        String isAnon = sc.next();
	        String country = sc.next();

	        if (amount > 100000 || isAnon.equals("YES") ||
	            country.equals("NorthKorea") || country.equals("Iran") || country.equals("Russia")) {
	            System.out.println("HIGH");
	        }
	        else if (amount >= 20000 && amount <= 100000) {
	            System.out.println("MEDIUM");
	        }
	        else {
	            System.out.println("LOW");
	        }
	    }
	}