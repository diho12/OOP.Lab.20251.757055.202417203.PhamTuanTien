package hust.soict.dsai.aims;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class Aims {
	public static void main(String[] args) {
		// Create a new cart
        Cart order = new Cart();

        // Create new DVD objects and add them to the cart
        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
            "The Lion King",
            "Animation",
            "Roger Allers",
            87,
            19.95f
        );
        order.addMedia(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
            "Star Wars",
            "Science Fiction",
            "George Lucas",
            87,
            24.95f
        );
        order.addMedia(dvd2);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc(
            "Aladdin",
            "Animation",
            "John Musker",
            90,
            18.99f
        );
        order.addMedia(dvd3);

        // Print total cost of items in the cart
        //System.out.println("Total cost is: " + order.totalCost());
        
        System.out.println("The total cost is " +order.totalCost());
	}
}
