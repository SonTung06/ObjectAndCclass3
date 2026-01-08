package HomeWork.Oop;
public class Product5 {
	String id;
    String name;
    double price;
    int quantity;
    public Product5(String id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public void display() {
        System.out.println(id + " | " + name + " | " + price + " | " + quantity);
    }
    public double getTotalValue() {
        return price * quantity;
    }
}
