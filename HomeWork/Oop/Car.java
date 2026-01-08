package HomeWork.Oop;
public class Car {
	String brand;
    String color;
    int speed;
    public Car(String brand, String color, int speed) {
        this.brand = brand;
        this.color = color;
        this.speed = speed;
    }
    void accelerate() {
        speed += 10;
    }
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Speed: " + speed);
    }
}
