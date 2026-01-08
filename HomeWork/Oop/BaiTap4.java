package HomeWork.Oop;
import java.util.*;
public class BaiTap4 {
	static Scanner sc = new Scanner(System.in);
    static Student4[] students;
    static int n = 0;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("========= MENU =========");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Sắp xếp sinh viên theo GPA tăng dần");
            System.out.println("4. Sắp xếp sinh viên theo tên A-Z");
            System.out.println("5. Tìm sinh viên theo mã");
            System.out.println("6. Tìm sinh viên theo tên");
            System.out.println("7. Liệt kê sinh viên có GPA >= X");
            System.out.println("0. Thoát");
            System.out.println("========================");
            System.out.print("Chọn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    sortByGPA();
                    displayStudents();
                    break;
                case 4:
                    sortByName();
                    displayStudents();
                    break;
                case 5:
                    findById();
                    break;
                case 6:
                    findByName();
                    break;
                case 7:
                    listByGPA();
                    break;
                case 0:
                    break;
            }
        } while (choice != 0);
    }
    static void inputStudents() {
        n = sc.nextInt();
        sc.nextLine();
        students = new Student4[n];
        for (int i = 0; i < n; i++) {
            String id = sc.nextLine();
            String name = sc.nextLine();
            int age = sc.nextInt();
            double gpa = sc.nextDouble();
            sc.nextLine();
            students[i] = new Student4(id, name, age, gpa);
        }
    }
    static void displayStudents() {
        for (Student4 s : students) {
            s.display();
        }
    }
    static void sortByGPA() {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (students[i].gpa > students[j].gpa) {
                    Student4 t = students[i];
                    students[i] = students[j];
                    students[j] = t;
                }
            }
        }
    }
    static void sortByName() {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (students[i].name.compareToIgnoreCase(students[j].name) > 0) {
                    Student4 t = students[i];
                    students[i] = students[j];
                    students[j] = t;
                }
            }
        }
    }
    static void findById() {
        String id = sc.nextLine();
        for (Student4 s : students) {
            if (s.id.equalsIgnoreCase(id)) {
                s.display();
                break;
            }
        }
    }
    static void findByName() {
        String name = sc.nextLine();
        for (Student4 s : students) {
            if (s.name.toLowerCase().contains(name.toLowerCase())) {
                s.display();
            }
        }
    }
    static void listByGPA() {
        double x = sc.nextDouble();
        for (Student4 s : students) {
            if (s.gpa >= x) {
                s.display();
            }
        }
    }
}
