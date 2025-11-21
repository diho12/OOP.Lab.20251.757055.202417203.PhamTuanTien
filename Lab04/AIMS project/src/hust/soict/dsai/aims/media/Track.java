package hust.soict.dsai.aims.media;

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

}
