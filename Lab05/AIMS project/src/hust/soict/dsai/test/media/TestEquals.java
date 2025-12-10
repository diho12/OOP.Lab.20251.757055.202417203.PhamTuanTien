package hust.soict.dsai.test.media;

import hust.soict.dsai.aims.media.DigitalVideoDisc;

public class TestEquals {
    public static void main(String[] args) {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("Star Wars", "Sci-Fi", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Sci-Fi", "George Lucas", 87, 24.95f);
        
        // Thay đổi tiêu đề để test khác nhau
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin", "Animation", "Guy Ritchie", 89, 18.99f);

        System.out.println("Testing equals():");
        System.out.println("DVD1 (Star Wars) == DVD2 (Star Wars): " + dvd1.equals(dvd2)); // Mong đợi: true
        System.out.println("DVD1 (Star Wars) == DVD3 (Aladdin): " + dvd1.equals(dvd3));   // Mong đợi: false
    }
}