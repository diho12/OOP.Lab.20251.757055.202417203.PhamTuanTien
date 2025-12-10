package hust.soict.dsai.aims.screen;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.DigitalVideoDisc;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector;
    private JTextField tfLength;

    public AddDigitalVideoDiscToStoreScreen(Store store, Cart cart) {
        super(store, cart);
        setTitle("Add DVD");
    }

    @Override
    protected void addSpecificFields(JPanel panel) {
        panel.add(new JLabel("Director:"));
        tfDirector = new JTextField();
        panel.add(tfDirector);
        
        panel.add(new JLabel("Length:"));
        tfLength = new JTextField();
        panel.add(tfLength);
    }

    @Override
    protected Media createMediaItem() {
        return new DigitalVideoDisc(tfTitle.getText(), tfCategory.getText(), tfDirector.getText(), 
                Integer.parseInt(tfLength.getText()), Float.parseFloat(tfCost.getText()));
    }
}