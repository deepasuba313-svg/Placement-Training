class Mobile
{
	private String brand;
	private String model;
	private int price;
	
	public void setValue(String brand, String model, int price)
	{
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	
	public void getValue()
	{
		System.out.println(brand);
		System.out.println(model);
		System.out.println(price);
		
	}
}
public class MobileModels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile m=new Mobile();
		m.setValue("SAMSUNG", "GALAXY-A21s",21000);
		m.getValue();
	}

}
