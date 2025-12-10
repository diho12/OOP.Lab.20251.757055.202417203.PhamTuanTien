package hust.soict.dsai.test.cart;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.screen.CartScreen;

public class CartScreenTest {
    public static void main(String[] args) {
        Cart cart = new Cart();
        
        // Thêm dữ liệu mẫu
        cart.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        cart.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f));
        cart.addMedia(new DigitalVideoDisc("Aladdin", "Animation", "Guy Ritchie", 89, 18.99f));
        cart.addMedia(new Book("Harry Potter", "Fantasy", 29.99f, 1));
        
        new CartScreen(cart);
    }
}