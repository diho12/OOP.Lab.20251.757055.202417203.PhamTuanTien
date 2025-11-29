package hust.soict.dsai.aims.media;
import java.util.*;

public class Track implements Playable {
	protected String title;
	protected int length;
	
	 public void play() {
	        System.out.println("Playing Track: " + this.title);
	        System.out.println("Track length: " + this.length);
	    }
	 
	public Track(String title,int length) {
		this.title=title;
		this.length=length;
	}
	
	public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || !(o instanceof Track)) {
            return false;
        }

        Track track = (Track) o;

        return this.length == track.length && 
               Objects.equals(this.title, track.title);
    }
	
}
