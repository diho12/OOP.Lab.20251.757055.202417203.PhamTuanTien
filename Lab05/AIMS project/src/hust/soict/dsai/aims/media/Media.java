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
	@Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Media) {
            Media other = (Media) obj;
            try {
                return this.title.equals(other.title);
            } catch (NullPointerException e) {
                return false;
            }
        }
        return false;
    }
	
	public void showMediaDetail() {
		System.out.println("Mat hang " +title + " ,category:" +category);
	}
	


}
