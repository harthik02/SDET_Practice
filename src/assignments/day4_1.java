package assignments;
import java.util.*;
interface Searchable{
	boolean searchbyKeyword(String Keyword);
}
abstract class LibraryItem implements Searchable{
	protected String title;
	protected int publicationyear;
	protected double rating;
	public LibraryItem(String title,int publicationyear,double rating) {
		this.title=title;
		this.publicationyear=publicationyear;
		this.rating=rating;
		
	}
	public String gettitle() {
		return title;
	}
	public int getpublicationyear() {
		return publicationyear;
	}
	public double getrating() {
		return rating;
	}
	
}
class Book extends LibraryItem{
	private String author;
	private String genre;
	private int pages;
	public Book(String title,int publicationyear,double rating,String author,String genre,int pages) {
		super(title,publicationyear,rating);
		this.author=author;
		this.genre=genre;
		this.pages=pages;
		
	}
	public String getauthor() {
		return author;
		
	}
	public String getgenre() {
		return genre;
	}
	public int getpages() {
		return pages;
	}
	@Override
	public boolean searchbyKeyword(String Keyword) {
		Keyword=Keyword.toLowerCase();
		return title.toLowerCase().contains(Keyword)|| author.toLowerCase().contains(Keyword)||genre.toLowerCase().contains(Keyword);
	}
}
class BookSorter{
	public static void sortBooks(List<Book> Books,String attribute,String order) {
		Comparator<Book> comparator = null;
		switch(attribute) {
		case "title":
			comparator = Comparator.comparing(b->b.gettitle().toLowerCase());
			break;
		case "publicationyear" :
			comparator=Comparator.comparingInt(
					Book :: getpublicationyear);
			break;
		case "author":
			comparator=Comparator.comparing(
					b->b.getauthor().toLowerCase());
			break;
		case "pages":
			comparator = Comparator.comparing(
					Book :: getpages);
			break;
		
		}
		if(comparator == null) return ;
		if(order.equalsIgnoreCase("desc")) {
			comparator=comparator.reversed();
		}
		Collections.sort(Books,comparator);
	}
}
public class day4_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<Book> books = new ArrayList<>();

	        books.add(new Book("Clean Code", 2008, 4.7,
	                "Robert Martin", "Programming", 464));

	        books.add(new Book("Effective Java", 2018, 4.8,
	                "Joshua Bloch", "Programming", 416));

	        books.add(new Book("The Alchemist", 1988, 4.3,
	                "Paulo Coelho", "Fiction", 208));

	        // 🔍 SEARCH
	        String keyword = "programming";
	        for (Book b : books) {
	            if (b.searchbyKeyword(keyword)) {
	                System.out.println(b.gettitle());
	            }
	        }

	        // 🔃 SORT
	        BookSorter.sortBooks(books, "title", "asc");

	        System.out.println("After Sorting:");
	        for (Book b : books) {
	            System.out.println(b.gettitle());
	}

}
}