public abstract class Product 
{
	private String name;
	private double price;
	private String category;
	
	public Product(String name,double price,String category)
	{
		if(name.isBlank() || name==null)
		{
			System.err.println("Name can't be empty or null!!1");
			System.exit(0);
		}
		
		else if(price<=0)
		{
			System.err.println("Price can't be negative!!!");
			System.exit(0);
		}
		
		else if(category.isBlank() || category==null)
		{
			System.err.println("Category can't be empty or null!!!");
			System.exit(0);
		}
		
		
		this.name=name;
		this.price=price;
		this.category=category;	
	}
	
	public abstract void applyDiscount(double percentage);
	public abstract double calculateTax();
	
	public void setPrice(double price)
	{
		this.price=price;
	}
	
	public double getPrice()
	{
		return this.price;
	}
	
	
	public String toString()
	{
		return "Product Name: "+this.name+"\nCategory: "+this.category+"\nPrice RS: "+this.price;
	}
	

}
