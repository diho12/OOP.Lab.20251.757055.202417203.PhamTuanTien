package hust.soict.dsai.aims;

import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.*;
import java.util.Scanner;

public class Aims {
	
	public static Cart cart = new Cart(); 
    
    public static Store store = new Store();
    
	public static void main(String[] args) {
		
		
		showMenu();

	}
	
	 public static void showMenu() {
	        System.out.println("AIMS:");
	        System.out.println("--------------------------------");
	        System.out.println("1. View store");
	        System.out.println("2. Update store");
	        System.out.println("3. See current cart");
	        System.out.println("0. Exit");
	        System.out.println("--------------------------------");
	        System.out.println("Please choose a number: 0-1-2-3");
	        
	        Scanner sc= new Scanner(System.in);
	        int c=sc.nextInt();
			 sc.nextLine();
			 
	        switch(c) {
			case 1:{
				store.showStore();
				storeMenu();
			}
			case 2:{
				updateStore();
			}
			case 3:cart.showCart();
			default: return;
		}
	    }
	 
	 public static void updateStore() {
		 Scanner sc= new Scanner(System.in);
		 System.out.println("You want to add(1) or remove(2) media?");
		 
		 int c=sc.nextInt();
		 sc.nextLine();
		 
		 switch(c) {
			case 1:{
				String x=sc.nextLine().toLowerCase();
				Media md=store.searchByTitle(x);
				cart.addMedia(md);
			}
			case 2:{
				String x=sc.nextLine().toLowerCase();
				Media md=store.searchByTitle(x);
				cart.removeMedia(md);
			}
			default: return;
			}
	 }

	    public static void storeMenu() {
	        System.out.println("Options:");
	        System.out.println("--------------------------------");
	        System.out.println("1. See a media’s details");
	        System.out.println("2. Add a media to cart");
	        System.out.println("3. Play a media");
	        System.out.println("4. See current cart");
	        System.out.println("0. Back");
	        System.out.println("--------------------------------");
	        System.out.println("Please choose a number: 0-1-2-3-4");
	        
	        Scanner sc=new Scanner(System.in);
	        int c=sc.nextInt();
			 sc.nextLine();
			
			switch(c) {
				case 1:{
					String x=sc.nextLine().toLowerCase();
					Media md=store.searchByTitle(x);
					mediaDetailsMenu(md);
				}
				case 2:{
					String x=sc.nextLine().toLowerCase();
					Media md=store.searchByTitle(x);
					cart.addMedia(md);				
				}
				case 3:{
					String x=sc.nextLine().toLowerCase();
					Media md=store.searchByTitle(x);
					md.play();
				}
				case 4:cart.showCart();
				
				case 0: showMenu();
				
				default: return;
			}
	        
	    }

	    public static void mediaDetailsMenu(Media md) {
	        System.out.println("Options:");
	        System.out.println("--------------------------------");
	        System.out.println("1. Add to cart");
	        System.out.println("2. Play");
	        System.out.println("0. Back");
	        System.out.println("--------------------------------");
	        System.out.println("Please choose a number: 0-1-2");
	        
	        Scanner sc=new Scanner(System.in);
	        int c=sc.nextInt();
			 sc.nextLine();
	        
	        switch(c) {
	        case 1:cart.addMedia(md);
	        case 2:md.play();
	        case 0:storeMenu();
	        default: return;
	        		
	        }
	    }

	    public static void cartMenu() {
	        System.out.println("Options:");
	        System.out.println("--------------------------------");
	        System.out.println("1. Filter medias in cart");
	        System.out.println("2. Sort medias in cart");
	        System.out.println("3. Remove media from cart");
	        System.out.println("4. Play a media");
	        System.out.println("5. Place order");
	        System.out.println("0. Back");
	        System.out.println("--------------------------------");
	        System.out.println("Please choose a number: 0-1-2-3-4-5");
	        
	        Scanner sc=new Scanner(System.in);
	        int c=sc.nextInt();
			 sc.nextLine();
	        
	        switch(c) {
	        case 1:filterCart();
	        case 2:sortCart();
	        case 3:{
	        String x=sc.nextLine().toLowerCase();
			Media md=store.searchByTitle(x);
			cart.removeMedia(md);	
			}
	        case 4:{
	        	String x=sc.nextLine().toLowerCase();
				Media md=store.searchByTitle(x);
				md.play();
	        }
	        case 5:{
	        	System.out.println("Order complete.");
	        	cart= new Cart();
	        }
	        case 0:showMenu();
	        default: return;
	        		
	        }
	    }
	    
	    public static void filterCart() {
	    	Scanner sc= new Scanner(System.in);
	    	int c=sc.nextInt();
			 sc.nextLine();
			 
			 System.out.println("You want to search by id(1) or by title(2)?");
			 switch(c) {
				case 2:{
					String x=sc.nextLine().toLowerCase();
					Media md=store.searchByTitle(x);
					mediaDetailsMenu(md);
				}
				case 1:{
					int x=sc.nextInt();
					Media md=store.searchById(x);
					mediaDetailsMenu(md);
				}
				default: return;
				}
	    }
	    
	    public static void sortCart() {
	    	Scanner sc= new Scanner(System.in);
	    	int c=sc.nextInt();
			 sc.nextLine();
			 
			 System.out.println("You want to sort by cost(1) or by title(2)?");
			 switch(c) {
				case 1:{
					cart.sortByCost();
				}
				case 2:{
					cart.sortByTitle();
				}
				default: return;
			 }
	    }	 
	    
	    
}
