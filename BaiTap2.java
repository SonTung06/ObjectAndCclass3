package HomeWork.Oop3;

import java.util.*;

public class BaiTap2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Employee[] employees = new Employee[100];
		int count = 0;
		int choice;

		do {
			System.out.println("===== EMPLOYEE MANAGEMENT =====");
			System.out.println("1. Thêm nhân viên");
			System.out.println("2. Hiển thị danh sách");
			System.out.println("3. Tăng lương nhân viên");
			System.out.println("4. Nhân viên lương cao nhất");
			System.out.println("5. Lương trung bình");
			System.out.println("6. Lọc theo phòng ban");
			System.out.println("0. Thoát");
			System.out.print("Chọn: ");
			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				System.out.print("Tên: ");
				String name = sc.nextLine();
				System.out.print("Chức vụ: ");
				String position = sc.nextLine();
				System.out.print("Lương: ");
				double salary = sc.nextDouble();
				sc.nextLine();
				System.out.print("Phòng ban: ");
				String department = sc.nextLine();

				employees[count++] = new Employee(name, position, salary, department);
				System.out.println(" Thêm nhân viên thành công");
				break;

			case 2:
				if (count == 0) {
					System.out.println("Danh sách trống");
				} else {
					for (int i = 0; i < count; i++) {
						System.out.println(employees[i]);
					}
				}
				break;

			case 3:
				System.out.print("Nhập ID nhân viên: ");
				String id = sc.nextLine();
				System.out.print("Phần trăm tăng lương: ");
				double percent = sc.nextDouble();

				boolean updated = false;
				for (int i = 0; i < count; i++) {
					if (employees[i].getEmployeeId().equals(id)) {
						employees[i].applyRaise(percent);
						updated = true;
						System.out.println(" Đã tăng lương.");
						break;
					}
				}
				if (!updated) {
					System.out.println("Không tìm thấy nhân viên");
				}
				break;

			case 4:
				if (count == 0)
					break;
				Employee max = employees[0];
				for (int i = 1; i < count; i++) {
					if (employees[i].getSalary() > max.getSalary()) {
						max = employees[i];
					}
				}
				System.out.println("Nhân viên lương cao nhất:");
				System.out.println(max);
				break;

			case 5:
				if (count == 0)
					break;
				double sum = 0;
				for (int i = 0; i < count; i++) {
					sum += employees[i].getSalary();
				}
				System.out.println("Lương trung bình: " + (sum / count));
				break;

			case 6:
				System.out.print("Nhập phòng ban: ");
				String dep = sc.nextLine();
				boolean found = false;
				for (int i = 0; i < count; i++) {
					if (employees[i].getDepartment().equalsIgnoreCase(dep)) {
						System.out.println(employees[i]);
						found = true;
					}
				}
				if (!found) {
					System.out.println("Không có nhân viên phòng ban này");
				}
				break;

			case 0:
				System.out.println("Thoát chương trình");
				break;

			default:
				System.out.println("Lựa chọn không hợp lệ");
			}
		} while (choice != 0);
	}

}
