package HomeWork.Oop2;
import java.util.*;
public class BaiTap3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BankAccount account = new BankAccount();
		int choice;
		do {
			System.out.println("========== MENU ==========");
			System.out.println("1. Tạo tài khoản");
			System.out.println("2. Nạp tiền");
			System.out.println("3. Rút tiền");
			System.out.println("4. Xem thông tin tài khoản");
			System.out.println("0. Thoát");
			System.out.print("Chọn chức năng: ");
			choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:
				account.input();
				break;
			case 2:
				System.out.print("Nhập số tiền cần nạp: ");
				double depositAmount = sc.nextDouble();
				account.deposit(depositAmount);
				break;
			case 3:
				System.out.print("Nhập số tiền cần rút: ");
				double withdrawAmount = sc.nextDouble();
				account.withdraw(withdrawAmount);
				break;
			case 4:
				account.display();
				break;
			case 0:
				System.out.println("Kết thúc chương trình");
				break;

			default:
				System.out.println("Lựa chọn không hợp lệ");
			}
		} while (choice != 0);
	}
}
