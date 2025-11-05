
public class ProductApp {

	public static void main(String[] args) {

		Product p = new Product();
		
		p.setPrice(1200);
		System.out.println(p.getPrice());
		
		p.setPrice(-500);
		System.out.println(p.getPrice());
		
		
	}

}
