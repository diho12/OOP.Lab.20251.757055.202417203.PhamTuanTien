package hust.soict.dsai.aims.screen;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfArtist;

    public AddCompactDiscToStoreScreen(Store store, Cart cart) {
        super(store, cart);
        setTitle("Add Compact Disc");
    }

    @Override
    protected void addSpecificFields(JPanel panel) {
        panel.add(new JLabel("Artist:"));
        tfArtist = new JTextField();
        panel.add(tfArtist);
    }

    @Override
    protected Media createMediaItem() {
        return new CompactDisc("Unknown Director", 0, tfTitle.getText(), tfCategory.getText(), Float.parseFloat(tfCost.getText()), (int)(Math.random() * 10000), tfArtist.getText());
    }
}