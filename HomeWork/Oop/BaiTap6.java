package HomeWork.Oop;
import java.util.*;
public class BaiTap6 {
	static Scanner sc = new Scanner(System.in);
	static Candidate[] candidates;
	static int n = 0;
	public static void main(String[] args) {
		int choice;
		do {
			System.out.println("=========== MENU ===========");
			System.out.println("1. Nhập danh sách thí sinh");
			System.out.println("2. Hiển thị danh sách");
			System.out.println("3. Thống kê số lượng thí sinh theo xếp loại");
			System.out.println("4. Tìm thí sinh có tổng điểm cao nhất");
			System.out.println("5. Tìm thí sinh có điểm Toán thấp nhất");
			System.out.println("6. Liệt kê thí sinh có điểm trung bình >= X");
			System.out.println("7. Sắp xếp theo điểm trung bình giảm dần");
			System.out.println("0. Thoát");
			System.out.println("============================");
			choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:
				inputCandidates();
				break;
			case 2:
				displayCandidates();
				break;
			case 3:
				statisticByRank();
				break;
			case 4:
				highestTotal();
				break;
			case 5:
				lowestMath();
				break;
			case 6:
				listByAverage();
				break;
			case 7:
				sortByAverageDesc();
				displayCandidates();
				break;
			case 0:
				break;
			}
		} while (choice != 0);
	}
	static void inputCandidates() {
		n = sc.nextInt();
		sc.nextLine();
		candidates = new Candidate[n];
		for (int i = 0; i < n; i++) {
			String id = sc.nextLine();
			String name = sc.nextLine();
			double math = sc.nextDouble();
			double physics = sc.nextDouble();
			double chemistry = sc.nextDouble();
			sc.nextLine();
			candidates[i] = new Candidate(id, name, math, physics, chemistry);
		}
	}
	static void displayCandidates() {
		if (candidates == null)
			return;
		for (Candidate c : candidates) {
			c.display();
		}
	}
	static void statisticByRank() {
		int gioi = 0, kha = 0, tb = 0, yeu = 0;
		for (Candidate c : candidates) {
			String r = c.getRank();
			if (r.equals("Giỏi"))
				gioi++;
			else if (r.equals("Khá"))
				kha++;
			else if (r.equals("Trung bình"))
				tb++;
			else
				yeu++;
		}
		System.out.println("Giỏi: " + gioi);
		System.out.println("Khá: " + kha);
		System.out.println("Trung bình: " + tb);
		System.out.println("Yếu: " + yeu);
	}
	static void highestTotal() {
		double max = candidates[0].getTotal();
		for (int i = 1; i < n; i++) {
			if (candidates[i].getTotal() > max) {
				max = candidates[i].getTotal();
			}
		}
		for (Candidate c : candidates) {
			if (c.getTotal() == max) {
				c.display();
			}
		}
	}
	static void lowestMath() {
		Candidate min = candidates[0];

		for (int i = 1; i < n; i++) {
			if (candidates[i].math < min.math) {
				min = candidates[i];
			}
		}

		min.display();
	}
	static void listByAverage() {
		double x = sc.nextDouble();
		for (Candidate c : candidates) {
			if (c.getAverage() >= x) {
				c.display();
			}
		}
	}
	static void sortByAverageDesc() {
		for (int i = 0; i < n - 1; i++) {
			for (int j = i + 1; j < n; j++) {
				if (candidates[i].getAverage() < candidates[j].getAverage()) {
					Candidate t = candidates[i];
					candidates[i] = candidates[j];
					candidates[j] = t;
				}
			}
		}
	}
}
