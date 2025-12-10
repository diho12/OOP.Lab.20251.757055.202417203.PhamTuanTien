package hust.soict.dsai.aims.media;
import java.util.*;
import hust.soict.dsai.aims.exception.PlayerException;

public class Track implements Playable {
	protected String title;
	protected int length;
	
	@Override
    public void play() throws PlayerException {
        if ( this.length > 0) {
            System.out.println("Playing Track: " + this.title);
            System.out.println("Track length: " + this.length);
        } else {
            throw new PlayerException("ERROR: Track length is non-positive!");
        }
    }
	 
	public Track(String title,int length) {
		this.title=title;
		this.length=length;
	}
	
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Track)) return false;
        Track other = (Track) obj;
        return (this.title.equals(other.title) && this.length == other.length);
    
	
}
}