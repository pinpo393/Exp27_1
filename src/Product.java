
public class Product {

	private int price;
	
	//setter
	public int getPrice() {
		return price;
	}
	
	//getter
	public void setPrice(int p) {
		if( p >= 0) {
			price = p;
		}
	}
	
}
