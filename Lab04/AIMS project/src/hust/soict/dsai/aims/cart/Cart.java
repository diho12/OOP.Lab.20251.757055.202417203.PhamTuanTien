package hust.soict.dsai.aims.cart;
import java.util.*;
import hust.soict.dsai.aims.media.*;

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
	
	//sort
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
		int c=0;
		for(Media med: itemOrdered) {
			c++;
			System.out.println(c +"Mat hang " +med.getTitle() + " ,cost:" +med.getCost());
		}
	}
	
	/*public static void main(String[] args) {
		Cart media= new Cart();
		CompactDisc a= new CompactDisc("N/A", 74, "Abbey Road", "Rock", 12.99f, 101, "The Beatles");
		DigitalVideoDisc b= new DigitalVideoDisc("Inception", "Sci-Fi", "Christopher Nolan", 148, 19.99f);
		Book c= new Book("The Hobbit", "Fantasy", 9.99f, 201);

		media.addMedia(a);
		media.addMedia(b);
		media.addMedia(c);

		for(Media m: media.itemOrdered) {
		    System.out.println(m.toString());
		}
	}*/
	
}
