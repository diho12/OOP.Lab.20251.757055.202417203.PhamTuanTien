package hust.soict.dsai.aims.screen;

import javax.swing.JLabel;
import javax.swing.JPanel;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {

    public AddBookToStoreScreen(Store store, Cart cart) {
        super(store, cart);
        setTitle("Add Book");
    }

    @Override
    protected void addSpecificFields(JPanel panel) {
        panel.add(new JLabel("")); 
        panel.add(new JLabel("")); 
    }

    @Override
    protected Media createMediaItem() {
        return new Book(tfTitle.getText(), tfCategory.getText(), Float.parseFloat(tfCost.getText()), (int)(Math.random() * 10000));
    }
}