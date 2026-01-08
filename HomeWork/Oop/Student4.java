package HomeWork.Oop;
public class Student4 {
	String id;
	String name;
	int age;
	double gpa;
	public Student4(String id, String name, int age, double gpa) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.gpa = gpa;
	}
	public void display() {
		System.out.println(id + " | " + name + " | " + age + " | " + gpa);
	}
}
