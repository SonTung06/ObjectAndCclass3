package HomeWork.Oop;
public class BaiTap2 {
	public static void main(String[] args) {
        Product p1 = new Product(); 
        Product p2 = new Product("P02", "Laptop");
        Product p3 = new Product("P03", "Phone", 15000000);
        p1.display();
        p2.display();
        p3.display();
    }
}
