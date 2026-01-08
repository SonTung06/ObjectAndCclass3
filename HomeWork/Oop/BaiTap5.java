package HomeWork.Oop;
import java.util.*;
public class BaiTap5 {
	static Scanner sc = new Scanner(System.in);
	static Product5[] products;
	static int n = 0;

	public static void main(String[] args) {
		int choice;
		do {
			System.out.println("========= MENU =========");
			System.out.println("1. Nhập danh sách sản phẩm");
			System.out.println("2. Hiển thị danh sách sản phẩm");
			System.out.println("3. Sắp xếp sản phẩm theo giá tăng dần");
			System.out.println("4. Sắp xếp sản phẩm theo tên A-Z");
			System.out.println("5. Tìm sản phẩm theo mã");
			System.out.println("6. Tìm sản phẩm theo tên");
			System.out.println("7. Tính tổng giá trị kho hàng");
			System.out.println("8. Liệt kê sản phẩm có số lượng < X");
			System.out.println("0. Thoát");
			System.out.println("========================");
			choice = sc.nextInt();
			sc.nextLine();
			switch (choice) {
			case 1:
				inputProducts();
				break;
			case 2:
				displayProducts();
				break;
			case 3:
				sortByPrice();
				displayProducts();
				break;
			case 4:
				sortByName();
				displayProducts();
				break;
			case 5:
				findById();
				break;
			case 6:
				findByName();
				break;
			case 7:
				totalInventoryValue();
				break;
			case 8:
				listByQuantity();
				break;
			case 0:
				break;
			}
		} while (choice != 0);
	}
	static void inputProducts() {
		n = Integer.parseInt(sc.nextLine());
		products = new Product5[n];
		for (int i = 0; i < n; i++) {
			String id = sc.nextLine();
			String name = sc.nextLine();
			double price = sc.nextDouble();
			int quantity = sc.nextInt();
			sc.nextLine();
			products[i] = new Product5(id, name, price, quantity);
		}
	}
	static void displayProducts() {
		for (Product5 p : products) {
			p.display();
		}
	}
	static void sortByPrice() {
		for (int i = 0; i < n - 1; i++) {
			for (int j = i + 1; j < n; j++) {
				if (products[i].price > products[j].price) {
					Product5 t = products[i];
					products[i] = products[j];
					products[j] = t;
				}
			}
		}
	}
	static void sortByName() {
		for (int i = 0; i < n - 1; i++) {
			for (int j = i + 1; j < n; j++) {
				if (products[i].name.compareToIgnoreCase(products[j].name) > 0) {
					Product5 t = products[i];
					products[i] = products[j];
					products[j] = t;
				}
			}
		}
	}
	static void findById() {
		String id = sc.nextLine();
		for (Product5 p : products) {
			if (p.id.equalsIgnoreCase(id)) {
				p.display();
				break;
			}
		}
	}
	static void findByName() {
		String name = sc.nextLine();
		for (Product5 p : products) {
			if (p.name.toLowerCase().contains(name.toLowerCase())) {
				p.display();
			}
		}
	}
	static void totalInventoryValue() {
		double total = 0;
		for (Product5 p : products) {
			total += p.getTotalValue();
		}
		System.out.println(total);
	}
	static void listByQuantity() {
		int x = sc.nextInt();
		for (Product5 p : products) {
			if (p.quantity < x) {
				p.display();
			}
		}
	}
}
