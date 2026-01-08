package HomeWork.Oop2;
import java.util.*;
public class Product {
	private String id;
    private String name;
    private double price;
    private int quantity;
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ID: ");
        id = sc.nextLine();
        System.out.print("Nhập tên sản phẩm: ");
        name = sc.nextLine();
        do {
            System.out.print("Nhập giá: ");
            price = sc.nextDouble();
        } while (price < 0);

        do {
            System.out.print("Nhập số lượng: ");
            quantity = sc.nextInt();
        } while (quantity < 0);
    }
    void updatePrice(double newPrice) {
        if (newPrice < 0) {
            System.out.println("Giá không hợp lệ!");
            return;
        }
        price = newPrice;
        System.out.println("Cập nhật giá thành công!");
    }
    void addQuantity(int amount) {
        if (amount <= 0) {
            System.out.println("Số lượng thêm phải > 0!");
            return;
        }
        quantity += amount;
        System.out.println("Nhập thêm số lượng thành công!");
    }
    void sell(int amount) {
        if (amount <= 0) {
            System.out.println("Số lượng bán phải > 0!");
            return;
        }
        if (amount > quantity) {
            System.out.println("Không đủ hàng để bán!");
            return;
        }
        quantity -= amount;
        System.out.println("Bán sản phẩm thành công!");
    }
    void display() {
        if (id == "") {
            System.out.println("Chưa có sản phẩm");
            return;
        }
        System.out.println("ID: " + id);
        System.out.println("Tên: " + name);
        System.out.println("Giá: " + price);
        System.out.println("Số lượng còn lại: " + quantity);
        System.out.println("Tổng giá trị tồn kho: " + (price * quantity));
    }
    public String getId() {
    	return id;
    }
    public String getName() {
    	return name;
    }
    public double getPrice() {
    	return price;
    }
    public int getQuantity() {
    	return quantity;
    }

}
