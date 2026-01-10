package HomeWork.Oop3;
public class Book {
	private static int totalBook = 0;
	private static int nextId = 1; 
	
	private String bookId;
	private String title;
	private String author;
	private double price;
	private boolean isAvailable;
	 
	public Book(String title,String author,double price) {
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.price = price;
		this.isAvailable = isAvailable;
		totalBook ++;
	}
	public String getBookId() {
		return bookId;
	}
	public String getTitle() {
		return title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	@Override
	public String toString() {
		return "Book{bookId='"+bookId+"',title='"+title+"',author='"+author+"',price='"+price+"',isAvailable='"+isAvailable+"'}";
	}
	@Override
	public boolean equals(Object obj) {
		if(this == obj) {
			return true;
		}
		if(obj == null) {
			return false;
		}
		if(this.getClass()!= obj.getClass()) {
			return false;
		}
		Book other = (Book) obj;
		return this.bookId.equals(other.bookId);
	}
	public static int getTotalBooks() {
		return totalBook;
	}
	public static Book findMostExpensiveBook(Book[] books, int count) {
		if(count == 0) return null; 
		Book max = books[0];
		for(int i=1;i<books.length;i++) {
			if(books[i].getPrice()>max.getPrice()) {
				max = books[i];
			}
		}
		return max;
	}
	public static Book[] getBooksByAuthor(Book[] books, int count, String author) {
		if(count==0)return null;
		int countResult =0;	
		Book[] result = new Book[count];
		for(int i = 0;i<count;i++) {
			if(books[i].getAuthor().equalsIgnoreCase(author)) {
				 result[countResult] = books[i];
				 countResult++;
			}
		}
		return result;
	}
}
