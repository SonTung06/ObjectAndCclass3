package HomeWork.Oop;
public class Product {
	String id;
	String name;
	double price;
	public Product() {
		this.id = "";
		this.name = "";
		this.price = 0;
	}
	public Product(String id, String name) {
		this.id = id;
		this.name = name;
		this.price = 0;
	}
	public Product(String id, String name, double price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}
	void display() {
		System.out.println("ID: " + id);
		System.out.println("Name: " + name);
		System.out.println("Price: " + price);
	}
}
