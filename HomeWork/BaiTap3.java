package HomeWork;
import java.util.*;

public class BaiTap3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		    System.out.println("Tên thiết bị:");
	        String ten = sc.nextLine();
	        System.out.println("Hãng sản xuất:");
	        String hang = sc.nextLine();
	        System.out.println("Số lượng:");
	        int soLuong = sc.nextInt();
	        System.out.println("Giá 1 sản phẩm:");
	        double gia = sc.nextDouble();
	        System.out.println("Năm sản xuất:");
	        int nam = sc.nextInt();
	        System.out.println("Trọng lượng:");
	        double trongLuong = sc.nextDouble();
	        System.out.println("Phiên bản:");
	        char phienBan = sc.next().charAt(0);      
	        int maThietBi = 1001;  
	        double tongGiaTri = soLuong * gia;
	        double tongTrongLuong = soLuong * trongLuong;
            System.out.println("----- THÔNG TIN THIẾT BỊ -----");
	        System.out.println("Mã thiết bị: " + maThietBi);
	        System.out.println("Tên thiết bị: " + ten);
	        System.out.println("Hãng sản xuất: " + hang);
	        System.out.println("Số lượng: " + soLuong);
	        System.out.println("Giá 1 SP: " + gia + " VNĐ");
	        System.out.println("Tổng giá trị: " + tongGiaTri + " VNĐ");
	        System.out.println("Trọng lượng SP : " + trongLuong + " kg");
	        System.out.println("Tổng trọng lượng: " + tongTrongLuong + " kg");
	        System.out.println("Năm sản xuất : " + nam);
	        System.out.println("Phiên bản: " + phienBan);
		

  }
}
