package HomeWork.Oop2;
import java.util.*;
public class User {
	Scanner sc = new Scanner(System.in);
	private String userName;
	private String password;
	private String email;
	void Input(String userName, String password, String email) {
		this.userName = userName;
		this.password = password;
		this.email = email;
	}
	void printInfor() {
		System.out.println(userName + " " + password + " " + email);
	}
	boolean login(String inputPassword) {
		return password !="" && password.equals(inputPassword);
	}
	boolean changePassword(String oldPass, String newPass) {
		if (login(oldPass)==false) {
			return false;
		}
		if (newPass.length() < 6) {
			System.out.println("Mật khẩu mới phải có ít nhất 6 ký tự");
			return false;
		}
		password = newPass;
		return true;
	}
	public String getUserName() {
		return userName;
	}
	public String getEmail() {
		return email;
	}
	
}
