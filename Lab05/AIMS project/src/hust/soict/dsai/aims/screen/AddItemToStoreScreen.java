package hust.soict.dsai.aims.screen;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import hust.soict.dsai.aims.store.Store;
import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.media.Media;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    protected Cart cart;
    protected JTextField tfTitle;
    protected JTextField tfCategory;
    protected JTextField tfCost;

    public AddItemToStoreScreen(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
        
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        
        cp.add(createNorth(), BorderLayout.NORTH);
        cp.add(createCenter(), BorderLayout.CENTER);
        
        setVisible(true);
        setSize(1024, 768);
    }

    JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");
        JMenuItem viewStore = new JMenuItem("View store");
        
        viewStore.addActionListener(e -> {
            new StoreScreen(store, cart);
            dispose();
        });
        menu.add(viewStore);
        menuBar.add(menu);
        
        JLabel header = new JLabel("Add Item to Store");
        header.setFont(new Font(header.getFont().getName(), Font.PLAIN, 50));
        header.setForeground(Color.CYAN);
        
        north.add(menuBar);
        north.add(header);
        return north;
    }

    JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(6, 2, 10, 10));

        center.add(new JLabel("Title:"));
        tfTitle = new JTextField();
        center.add(tfTitle);
        
        center.add(new JLabel("Category:"));
        tfCategory = new JTextField();
        center.add(tfCategory);
        
        center.add(new JLabel("Cost:"));
        tfCost = new JTextField();
        center.add(tfCost);
        
        addSpecificFields(center);
        
        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Media media = createMediaItem();
                if (media != null) {
                    store.addMedia(media);
                    JOptionPane.showMessageDialog(null, "Item added successfully!");
                }
            }
        });
        center.add(btnAdd);
        
        return center;
    }
    
    protected abstract void addSpecificFields(JPanel panel);
    protected abstract Media createMediaItem();
}