package HomeWork.Oop2;

import java.util.*;

public class BankAccount {
	private String accountNumber;
	private String ownerName;
	private double balance;
	void input() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nhập số tài khoản: ");
		accountNumber = sc.nextLine();
		System.out.print("Nhập tên chủ tài khoản: ");
		ownerName = sc.nextLine();
		do {
			System.out.print("Nhập số dư ban đầu: ");
			balance = sc.nextDouble();
		} while (balance < 0);
	}
	void deposit(double amount) {
		if (amount <= 0) {
			System.out.println("Số tiền nạp phải > 0");
			return;
		}
		balance += amount;
		System.out.println("Nạp tiền thành công");
	}
	void withdraw(double amount) {
		if (amount <= 0) {
			System.out.println("Số tiền rút phải > 0");
			return;
		}
		if (amount > balance) {
			System.out.println("Số dư không đủ");
			return;
		}
		balance -= amount;
		System.out.println("Rút tiền thành công");
	}
	 void display() {
		if (accountNumber == null) {
			System.out.println("Chưa có tài khoản");
			return;
		}
		System.out.println("Số tài khoản: " + accountNumber);
		System.out.println("Chủ tài khoản: " + ownerName);
		System.out.println("Số dư: " + balance);
	}

}
