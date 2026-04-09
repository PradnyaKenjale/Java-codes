
class Mobile1
{
	String brand;
	int price;
	static String name;
	
	 //Static block is called only once irrespective of how many objects you create
	static
	{
		name = "Phone";
		System.out.println("in static block");
	}
	
	public Mobile1()
	{
		brand = "";
		price = 200 ;
		System.out.println("in constructor");
	}
	
	public void show()
	{
		// In non static methods we can use static variable
		System.out.println(brand + " : " + price + " : " + name);
		
	}
	
	public static void show1(Mobile1 obj1)
	{
		System.out.println(obj1.brand + " : " + obj1.price + " : " + name);
	}
	
}
public class Staic_Block_17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Mobile1 obj1 = new Mobile1();
		obj1.brand = "Apple";
		obj1.price = 1500;
		Mobile1.name = "SmartPhone";
		
		Mobile1 obj2 = new Mobile1();
		obj2.brand = "Samsung";
		obj2.price = 1700;
		Mobile.name = "SmartPhone";
		
		obj1.show();
		obj2.show();
		
		Mobile1.show1(obj1);
	}

}
