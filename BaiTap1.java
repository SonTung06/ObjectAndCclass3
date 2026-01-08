package HomeWork.Oop3;

import java.util.*;

public class BaiTap1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Book[] books = new Book[100];
		int count = 0;
		int choice;
		do {
			System.out.println("===== BOOK MANAGEMENT =====");
			System.out.println("1.Thêm sách");
			System.out.println("2. Hiển thị danh sách sách");
			System.out.println("3. Tìm sách đắt nhất");
			System.out.println("4. Tìm sách theo tác giả");
			System.out.println("5. Hiển thị tổng số sách");
			System.out.println("0. Thoát");
			choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:
				System.out.print("Nhập tiêu đề: ");
				String title = sc.nextLine();

				System.out.print("Nhập tác giả: ");
				String author = sc.nextLine();

				System.out.print("Nhập giá: ");
				double price = sc.nextDouble();

				books[count] = new Book(title, author, price);
				count++;
				break;
			case 2:
				if(count == 0) {
					System.out.println("Danh sách sách đang bị rỗng");
				}
				for(int i=0;i<count;i++) {
					System.out.println(books[i]);
				}
			case 3:
				Book maxBook = Book.findMostExpensiveBook(books, count);
				System.out.println("Danh sách sách đắt nhất: ");
				System.out.println(maxBook);
			case 4:
				System.out.println("Nhập tên tác giả: ");
				String searchAuthor = sc.nextLine();
				Book[] bookAuthor = Book.getBooksByAuthor(books,count,searchAuthor);
				for (int i = 0; i < bookAuthor.length; i++) {
                    if (bookAuthor[i] != null) {
                        System.out.println(bookAuthor[i]);
                    }
				}
             case 5:
            	 System.out.println("Tổng số sách: " + Book.getTotalBooks());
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
