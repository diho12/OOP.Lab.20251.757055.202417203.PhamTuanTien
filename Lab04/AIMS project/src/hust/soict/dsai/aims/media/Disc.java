package hust.soict.dsai.aims.media;

public class Disc extends Media {
	protected String director;
	protected int length;
	
	public Disc() {
		
	}
	
	public Disc(String director,int length,String title,String category,float cost,int id) {
		super( title, category, cost, id);
		this.director=director;
		this.length=length;
		// TODO Auto-generated constructor stub
	}

}
