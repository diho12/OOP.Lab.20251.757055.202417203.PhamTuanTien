package hust.soict.dsai.aims.cart;

import java.util.*;
import hust.soict.dsai.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Cart {
	Scanner sc = new Scanner(System.in);
	private ObservableList<Media> itemOrdered = FXCollections.observableArrayList();
	public float totalCost = 0; 
	
	public Cart() {
		
	}
	
	public ObservableList<Media> getItemsOrdered() {
		return itemOrdered;
	}
	
	public void addMedia(Media media) {
		itemOrdered.add(media);
		System.out.println("Adding complete");
		totalCost += media.getCost();
	}

	public void removeMedia(Media media) {
		if(itemOrdered.contains(media)) {
			itemOrdered.remove(media);
			System.out.println("Remove complete");
			totalCost -= media.getCost();
		} else {
			System.out.println("Cant find this in your cart");
		}
	}
	
	public float totalCost() {
		return totalCost;
	}
	
	public void sortByTitle() {
		itemOrdered.sort((m1, m2) -> {
		    int result = m1.compareByTitle(m2);
		    if (result == 0) {
		        result = m1.compareByCost(m2); 
		    }
		    return result;
		});
	}

	public void sortByCost() {
		itemOrdered.sort((m1, m2) -> m1.compareByCost(m2));
	}
	
	public void showCart() {
		int c = 0;
		for(Media med: itemOrdered) {
			c++;
			System.out.println(c + "Mat hang " + med.getTitle() + " ,cost:" + med.getCost());
		}
	}
}