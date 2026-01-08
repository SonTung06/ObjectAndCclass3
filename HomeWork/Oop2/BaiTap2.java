package HomeWork.Oop2;
import java.util.*;
public class BaiTap2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Product product = new Product();
		int choice;
		do {
			System.out.println("========== MENU ==========");
			System.out.println("1. Nhập sản phẩm");
			System.out.println("2. Cập nhật giá");
			System.out.println("3. Nhập thêm số lượng");
			System.out.println("4. Bán sản phẩm");
			System.out.println("5. Hiển thị thông tin sản phẩm");
			System.out.println("0. Thoát");
			System.out.println("=========================");
			System.out.print("Chọn chức năng: ");
			choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:
				product.input();
				break;

			case 2:
				System.out.print("Nhập giá mới: ");
				double newPrice = sc.nextDouble();
				product.updatePrice(newPrice);
				break;

			case 3:
				System.out.print("Nhập số lượng cần thêm: ");
				int add = sc.nextInt();
				product.addQuantity(add);
				break;

			case 4:
				System.out.print("Nhập số lượng bán: ");
				int sell = sc.nextInt();
				product.sell(sell);
				break;

			case 5:
				product.display();
				break;

			case 0:
				System.out.println("Kết thúc chương trình.");
				break;

			default:
				System.out.println("Lựa chọn không hợp lệ!");
			}

		} while (choice != 0);
	}
}
