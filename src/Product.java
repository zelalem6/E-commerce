

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:30:42 PM
 */
public class Product {

	private Integer productId;
	private String name;
	private String description;
	private Decimal price;
	private Integer stockQuantity;
	private ProductStatus status;
	public Catagory m_Catagory;

	public Product(){

	}

	public void finalize() throws Throwable {

	}
	public void addProduct(){

	}

	public void updateProduct(){

	}

	public void removeProduct(){

	}

	/**
	 * 
	 * @param quantity
	 */
	public Boolean checkAvailability(Integer quantity){
		return false;
	}
}//end Product