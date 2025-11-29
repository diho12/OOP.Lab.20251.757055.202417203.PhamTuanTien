package hust.soict.dsai.aims.media;
import java.util.*;

public abstract class Media implements Comparable<Media> {
	
	protected String title;
	protected String category;
	protected float cost;
	protected int id;
	
	public Media() {
	}
    
	public Media(String title,String category,float cost,int id) {
		this.title=title;
		this.category=category;
		this.cost=cost;
		this.id=id;
		// TODO Auto-generated constructor stub
	}
	//accestor
	public float getCost(){
		return cost;
	}
	public String getTitle() {
		return title;
	}
	public int getId() {
		return id;
	}
	
	//help
	public int compareTo(Media other) {
        // Ví dụ: Sắp xếp mặc định theo title
        return this.title.compareTo(other.getTitle()); 
    }
	public int compareByTitle(Media other) {
        return this.title.compareTo(other.getTitle());
    }
	public int compareByCost(Media other) {
	    return Double.compare(this.cost, other.getCost()); 
	}
	public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || !(o instanceof Media)) {
            return false;
        }

        Media media = (Media) o;

        return Objects.equals(this.title, media.title);
    }
	
	public void showMediaDetail() {
		System.out.println("Mat hang " +title + " ,category:" +category);
	}
	
	public void play() {
		
	}

}
