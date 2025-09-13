public class PhysicalProduct extends Product
{
	private double shippingWeight;
	
	public PhysicalProduct(String name,double price,String category,double shippingWeight)
	{
		super(name,price,category);
		
		if(shippingWeight<0)
		{
			System.err.println("Shipping weight can't be negative!!!");
			
			System.exit(0);
		}
		
		this.shippingWeight=shippingWeight;
		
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
		return this.getPrice()*0.08;
	}
	
	public double calculateShippingCost()
	{
		return this.shippingWeight*5;
	}
	
	public String toString()
	{
		return super.toString()+"\nShipping Weight: "+this.shippingWeight;
	}
}
