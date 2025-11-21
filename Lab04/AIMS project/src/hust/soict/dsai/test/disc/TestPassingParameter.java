package hust.soict.dsai.test.disc;
import hust.soict.dsai.aims.*;
import hust.soict.dsai.aims.media.DigitalVideoDisc;


public class TestPassingParameter {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        DigitalVideoDisc jungleDVD = new DigitalVideoDisc("Jungle");
        DigitalVideoDisc cinderellaDVD = new DigitalVideoDisc("Cinderella");

        swap(jungleDVD, cinderellaDVD);
        System.out.println("jungleDVD title: " + jungleDVD.getTitle());
        System.out.println("cinderellaDVD title: " + cinderellaDVD.getTitle());
        System.out.println();
        
        //jungleDVD = jungleDVD.changeTitle( cinderellaDVD.getTitle());
        //jungleDVD = new DigitalVideoDisc(cinderellaDVD.getTitle());
        System.out.println("jungleDVD title: " + jungleDVD.getTitle());
        System.out.println("cinderellaDVD title: " + cinderellaDVD.getTitle());
    }
    
    
    /*public static void swap(Object o1, Object o2) {
        Object tmp = o1;
        o1 = o2;
        o2 = tmp;
    }
    */
    //right swap method
    public static void swap(DigitalVideoDisc d1, DigitalVideoDisc d2) {
        String temp = d1.getTitle();
        d1.setTitle(d2.getTitle());
        d2.setTitle(temp);
    }
}