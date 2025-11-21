package hust.soict.dsai.aims.cart;
import java.util.*;

import hust.soict.dsai.aims.media.Media;

public class Cart {
	Scanner sc= new Scanner(System.in);
	private ArrayList<Media> itemOrdered= new ArrayList<Media>();
	public float totalCost=0; 
	
	public Cart() {
		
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
		else System.out.println("Cant find this in your cart");
	}
	
	public float totalCost() {
		return totalCost;
	}
	
}
