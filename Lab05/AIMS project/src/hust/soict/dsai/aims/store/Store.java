package hust.soict.dsai.aims.store;
import java.util.*;

import hust.soict.dsai.aims.media.Media;

public class Store {
	Scanner sc= new Scanner(System.in);
	private ArrayList<Media> itemOrdered= new ArrayList<Media>();
	
	public Store() {
		
	}
	
	public void addMedia(Media media) {
		itemOrdered.add(media);
		System.out.println("Adding complete");
	}
	
	public void removeMedia(Media media) {
		if(itemOrdered.contains(media)) {
			itemOrdered.remove(media);
			System.out.println("Remove complete");
		}
		else System.out.println("Cant find this in your store");
	}
	
	public ArrayList<Media> getItemsInStore(){
		return itemOrdered;
	}

	public void showStore() {
		int c=0;
		for(Media med: itemOrdered) {
			c++;
			System.out.println(c +"Mat hang " +med.getTitle() + " ,cost:" +med.getCost());
		}
	}
	
	public Media searchByTitle(String x) {
		for(Media med: itemOrdered) {
			if(med.getTitle().equalsIgnoreCase(x)) return med;
		}
		System.out.println("Can not found.");
		return null;
	}
	
	public Media searchById(int x) {
		if(x> itemOrdered.size() || x<=0) return null; 
		x--;
		return itemOrdered.get(x);
	}
	
	
}
