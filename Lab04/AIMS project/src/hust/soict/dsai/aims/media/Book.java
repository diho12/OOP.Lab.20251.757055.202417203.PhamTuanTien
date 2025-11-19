package hust.soict.dsai.aims.media;
import java.util.*;

public class Book extends Media {
    private List<String> authors= new ArrayList<String>();


	public Book() {
		// TODO Auto-generated constructor stub
	}
	
	public void addAuthor(String authorName) {
		if(!authors.contains(authorName)) authors.add(authorName);
		else System.out.println("Author already exist!");
	}
	public void removeAuthor(String authorName) {
		if(authors.contains(authorName)) authors.remove(authorName);
		else System.out.println("Author does not exist!");
	}
}
