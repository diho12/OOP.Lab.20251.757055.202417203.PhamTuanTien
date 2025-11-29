package hust.soict.dsai.aims.media;
import java.util.*;

public class CompactDisc extends Disc implements Playable {
	private String artist;
	private List<Track> tracks= new ArrayList<Track>();
	private static int lengths =0;
	
	public void play() {
        System.out.println("Playing CD: " + title);
        System.out.println("CD length: " + lengths);

        for (Track track : tracks) {
            track.play();
        }
    }
	
	public CompactDisc(String director,int length,String title,String category,float cost,int id,String artist) {
		super(director, length, title, category, cost, id);
		this.artist=artist;
		// TODO Auto-generated constructor stub
	}
	
	public String getArtist() {
		return artist;
	}
	public int getLength() {
		return length;
	}
	
	public void addTrack(Track a) {
		if(!tracks.contains(a)) {tracks.add(a); length+=a.length;}
		else System.out.println("Author already exist!");
	}
	public void removeTrack(Track a) {
		if(tracks.contains(a)) {tracks.remove(a); length-=a.length;}
		else System.out.println("Author does not exist!");
	}
	
	public String toString() {
		String discInfo = title + " - " + category + " - " + director + " - " + lengths + " mins - $" + cost;
		return discInfo;
	}
	
}

