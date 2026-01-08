package HomeWork.Oop;

public class BaiTap3 {
	public static void main(String[] args) {
		Car[] cars = new Car[2];
		cars[0] = new Car("Toyota", "Red", 60);
		cars[1] = new Car("BMW", "Black", 80);
		for (int i = 0; i < cars.length; i++) {
			cars[i].accelerate();
			cars[i].displayInfo();
		}
	}

}
