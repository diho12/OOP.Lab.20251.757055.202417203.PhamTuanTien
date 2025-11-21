package hust.soict.dsai.aims.store;
import java.util.*;

import hust.soict.dsai.aims.media.Media;

public class Store {
	Scanner sc= new Scanner(System.in);
	private ArrayList<Media> itemOrdered= new ArrayList<Media>();
	public float totalCost=0; 
	
	public Store() {
		
	}
	
	public void addMedia(Media media ) {
		itemOrdered.add(media);
		System.out.println("Adding complete");
		
		totalCost+= media.getCost();
	}
	
	public void removeMedia(Media media) {
		if(itemOrdered.contains(media)) {
			itemOrdered.remove(media);
			System.out.println("Remove complete");
			
			totalCost-= media.getCost();
		}
		else System.out.println("Cant find this in your store");
	}
	
	public float totalCost() {
		return totalCost;
	}
	
}
