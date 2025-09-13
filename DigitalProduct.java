
public class DigitalProduct extends Product
{
	
	private String licenseKey;
	
	public DigitalProduct(String name,double price,String category,String licenseKey)
	{
		super(name,price,category);
		
		if(licenseKey.isBlank())
		{
			System.err.println("License key can't be blank!!");
			System.exit(0);
		}
		
		this.licenseKey=licenseKey;
	}
	
	@Override
	public void applyDiscount(double percentage)
	{
		double discount=this.getPrice()*percentage/100;
//		double finalPrice=this.getPrice()-discount;
		
		this.setPrice(this.getPrice()-discount);
		
		System.out.println("Discount applied :"+discount);
		System.out.println("New price :"+this.getPrice());
		
	}
	
	@Override
	public double calculateTax()
	{
		return this.getPrice()*0.05;
	}
	
	@Override
	public String toString()
	{
		return super.toString()+"\nLicense Key: "+this.licenseKey;
	}
	
}
