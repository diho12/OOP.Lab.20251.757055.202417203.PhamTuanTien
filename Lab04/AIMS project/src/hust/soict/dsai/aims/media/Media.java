package hust.soict.dsai.aims.media;

public abstract class Media {
	
	protected String title;
	protected String category;
	protected float cost;
	protected int id;
	
	public Media() {
	}
    
	public Media(String title,String category,float cost,int id) {
		this.title=title;
		this.category=category;
		this.cost=cost;
		this.id=id;
		// TODO Auto-generated constructor stub
	}
	
	public float getCost(){
		return cost;
	}
	public String getTitle() {
		return title;
	}

}
