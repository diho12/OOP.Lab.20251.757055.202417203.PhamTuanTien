package hust.soict.dsai.aims.cart;
import java.util.Scanner;

import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class Cart {
	Scanner sc= new Scanner(System.in);
	public static final int MAX_DVD_ORDERED=20;
	private static DigitalVideoDisc isOrdered[] = new DigitalVideoDisc[MAX_DVD_ORDERED];
	public int qtyOrdered=0;
	
	public void showCart() {
        System.out.println("********** CART CONTENT **********");
        for (int i = 0; i < qtyOrdered; i++) {
            DigitalVideoDisc disc = isOrdered[i];
            System.out.println((i + 1) + ". " + disc.getTitle() + " - " + disc.getCategory()
                    + " - " + disc.getDirector() + " - " + disc.getLength() + " mins - $" + disc.getCost());
        }
        System.out.println("Total cost: $" + totalCost());
        System.out.println("**********************************");
        
    }
	
	//CRUD
	public void addDVD(DigitalVideoDisc... dvdList) {
	    for (DigitalVideoDisc disc : dvdList) {
	        addDVD(disc);
	    }
	}
	public void addDVD(DigitalVideoDisc dvd1,DigitalVideoDisc dvd2) {
		addDVD(dvd1);
		addDVD(dvd2);
	}
	public void addDVD(DigitalVideoDisc disc) {
		
		if(qtyOrdered ==20) {System.out.println("Cart is full, please purchase or remove DVD");  return;}  //full  
		
		qtyOrdered++;
		int a= qtyOrdered-1 ;
		isOrdered[a]= disc;
			
		System.out.println(disc.getTitle()  +" have been added.");
	}
	
	public void removeDVD() {
	    showCart();

	    if (qtyOrdered == 0) {
	        System.out.println("No DVD in the cart");
	        return;
	    }

	    System.out.print("Enter the number of the DVD to remove: ");
	    int a = sc.nextInt();

	    // check input validity
	    if (a < 1 || a > qtyOrdered) {
	        System.out.println("Invalid selection!");
	        return;
	    }

	    // shift elements to the left to fill the gap
	    for (int i = a - 1; i < qtyOrdered - 1; i++) {
	        isOrdered[i] = isOrdered[i + 1];
	    }

	    // remove the last element
	    isOrdered[qtyOrdered - 1] = null;
	    qtyOrdered--;

	    System.out.println("Deleted successfully!");
	}
	
	//search
	public static void searchId(int id) {
	    try {
	    	int isMatched=0;
	        for (DigitalVideoDisc disc : isOrdered) {
	        	if (disc == null) continue;
	            if (disc.getId() == id) {
	            	isMatched++;
	                System.out.println(disc.toString()); 
	            }
	        }
	        if(isMatched ==0) System.out.println( "No disc found with id: " + id);
	    } catch (Exception e) {
	        System.out.println( "Error while searching: " + e.getMessage());
	    }
	}
	
	public static void searchTitle(String title) {
	    try {
	    	int isMatched=0;
	    	String loTitle=title.toLowerCase();
	        for (DigitalVideoDisc disc : isOrdered) {
	        	if (disc == null) continue;
	        	String discTitle= disc.getTitle().toLowerCase();
	            if (discTitle.contains(loTitle)) {
	            	isMatched++;
	            	System.out.println( disc.toString());
	            }
	        }
	        if(isMatched ==0) System.out.println( "No disc found with title: " + title);
	    } catch (Exception e) {
	    	System.out.println( "Error while searching: " + e.getMessage());
	    }
	}
	//
	public double totalCost() {
		
		double sum=0;
		for(int i=0;i<qtyOrdered ;i++) {
			sum+= isOrdered[i].getCost();
		}
		return sum;
	}
	
}
