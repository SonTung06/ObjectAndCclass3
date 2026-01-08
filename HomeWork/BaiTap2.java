package HomeWork;
import java.util.*;

public class BaiTap2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập Họ Tên: ");
		String name = sc.nextLine();
		System.out.println("Nhập Tuổi: ");
		short age = sc.nextShort();
		System.out.println("Nhập giới tính: ");
		String sex = sc.next();
		System.out.println("Nhập điểm trung bình: ");
		float averange = sc.nextFloat();
		System.out.println("Nhập học bổng: ");
		int Scolarship = sc.nextInt();
		System.out.println("Nhập lớp: ");
		String classes = new Scanner(System.in).nextLine();
		System.out.println("Nhập mã HS: ");
		int StudentCode = sc.nextInt();
		System.out.println("Nhập số điện thoại: " );
		long phone = sc.nextLong();
		System.out.println("Họ Tên: "+name);
		System.out.println("Tuổi: "+age);
		System.out.println("Giới tính: "+sex);
		System.out.println("Điểm trung bình: "+averange);
		System.out.println("Học Bổng: "+Scolarship);
		System.out.println("lớp: "+classes);
		System.out.println("mã Hs: "+StudentCode);
		System.out.println("Số điện thoại: "+phone);
	}

}
