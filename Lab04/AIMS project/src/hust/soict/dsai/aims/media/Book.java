package hust.soict.dsai.aims.media;
import java.util.*;

public class Book extends Media {
    private List<String> authors= new ArrayList<String>();

	public Book(String title,String category,float cost,int id) {
		super( title, category, cost, id);
	}
	
	public void play() {
        System.err.println("ERROR: Book " + this.getTitle() + " cannot be played.");
    }
	
	public void addAuthor(String authorName) {
		if(!authors.contains(authorName)) authors.add(authorName);
		else System.out.println("Author already exist!");
	}
	public void removeAuthor(String authorName) {
		if(authors.contains(authorName)) authors.remove(authorName);
		else System.out.println("Author does not exist!");
	}
	
	public String toString() {
		String au=new String();
		for(String a: authors) {
			au+= a +" ";
		}
		return ("Sach : " +title +",Gia : " +cost +",Tac gia: " +au);
	}
}
