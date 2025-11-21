package hust.soict.dsai.aims.store;
import java.util.*;

import hust.soict.dsai.aims.media.Media;

public class Store {
	Scanner sc= new Scanner(System.in);
	private ArrayList<Media> itemOrdered= new ArrayList<Media>();
	
	public Store() {
		
	}
	
	public void addMedia(Media media ) {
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

	public void showStore() {
		for(Media med: itemOrdered) {
			System.out.println("Mat hang " +med.getTitle() + " ,cost:" +med.getCost());
		}
	}
}
