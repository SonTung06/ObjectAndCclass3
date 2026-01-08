package HomeWork.Oop2;

import java.util.*;
public class BaiTap1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		User user = new User();
		int choice = 0;
		do {
			System.out.println("========== MENU ==========");
            System.out.println("1. Tạo user");
            System.out.println("2. Đăng nhập");
            System.out.println("3. Đổi mật khẩu");
            System.out.println("4. Hiển thị thông tin user");
            System.out.println("0. Thoát");
            System.out.println("==========================");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());
            switch(choice) {
            case 1:
            	System.out.println("Nhập tên user: ");
            	String username = sc.nextLine();
            	System.out.println("Nhập tên Mật khẩu: ");
            	String password = sc.nextLine();
            	System.out.println("Nhập tên email: ");
            	String email = sc.nextLine();
            	user.Input(username, password, email);
            	System.out.println("Tạp thành công");
            	break;
            case 2:
                System.out.print("Nhập mật khẩu: ");
                String loginPass = sc.nextLine();
                if (user.login(loginPass)) {
                    System.out.println("Đăng nhập thành công!");
                } else {
                    System.out.println("Sai mật khẩu!");
                }
                break;

            case 3:
                System.out.print("Nhập mật khẩu cũ: ");
                String oldPass = sc.nextLine();
                System.out.print("Nhập mật khẩu mới: ");
                String newPass = sc.nextLine();
                if (user.changePassword(oldPass, newPass)) {
                    System.out.println("Đổi mật khẩu thành công!");
                } else {
                    System.out.println("Đổi mật khẩu thất bại!");
                }
                break;

            case 4:
                user.printInfor();
                break;

            case 0:
                System.out.println("Kết thúc chương trình.");
                break;

            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
		} while (choice!=0);
	}
}
