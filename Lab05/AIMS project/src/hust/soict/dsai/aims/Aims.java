package hust.soict.dsai.aims;

import javax.swing.JOptionPane;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class Aims {

    public static void main(String[] args) {
        DigitalVideoDisc dvdError = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", -1, 19.95f);
        
        DigitalVideoDisc dvdOk = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);

        System.out.println("--- Testing Play Method ---");

        try {
            System.out.println("1. Playing valid DVD:");
            dvdOk.play();
            System.out.println("-> OK.");
        } catch (PlayerException e) {
            e.printStackTrace();
        }

        System.out.println("\n--------------------------------");

        try {
            System.out.println("2. Playing invalid DVD:");
            dvdError.play();
        } catch (PlayerException e) {
            System.err.println("-> Exception caught!");
            System.err.println("Message: " + e.getMessage());
            
            JOptionPane.showMessageDialog(null, e.getMessage(), "Illegal DVD Length", JOptionPane.ERROR_MESSAGE);
        }
    }
}