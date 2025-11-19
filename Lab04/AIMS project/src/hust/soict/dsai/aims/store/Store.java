package hust.soict.dsai.aims.store;

import java.util.Scanner;

import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class Store {
	private DigitalVideoDisc itemInStore[] = new DigitalVideoDisc[100];
	Scanner sc= new Scanner(System.in);
	private static int qtyOrdered=0;
	
	
	public void showStore() {
        System.out.println("********** STORE CONTENT **********");
        for (int i = 0; i < qtyOrdered; i++) {
            DigitalVideoDisc disc = itemInStore[i];
            System.out.println((i + 1) + ". " + disc.getTitle() + " - " + disc.getCategory()
                    + " - " + disc.getDirector() + " - " + disc.getLength() + " mins - $" + disc.getCost());
        }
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
		itemInStore[a]= disc;
			
		System.out.println(disc.getTitle()  +" have been added.");
	}
	
	public void removeDVD() {
	    showStore();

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
	    	itemInStore[i] = itemInStore[i + 1];
	    }

	    // remove the last element
	    itemInStore[qtyOrdered - 1] = null;
	    qtyOrdered--;

	    System.out.println("Deleted successfully!");
	}
	
}
