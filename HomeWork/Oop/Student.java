package HomeWork.Oop;
import java.util.*;
public class Student {
	String id;
	String name;
	int age;
	double gpa;
	public Student() {
		String id= "No id";
		String name="No name";
		int age = 0;
		double gpa = 0;
	}
	public Student(String id, String name, int age, double gpa) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.gpa = gpa;
	}
	void input() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhap ID :");
		id = sc.nextLine();
		System.out.print("Nhap name: ");
		name = sc.nextLine();
		System.out.print("Nhap age :");
		age = sc.nextInt();
		System.out.println("Nhap gpa");
		gpa = sc.nextDouble();
	}
	void output() {
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
		System.out.println(gpa);
	}
	
}
