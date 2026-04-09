
class Mobile
{
	String brand;
	int price;
	static String name;  // Variable is commomn for all objects using static keyword
	//Static variable is shared by all the objects
	// Static variable --> class member
	
	public void show()
	{
		// In non static methods we can use static variable
		System.out.println(brand + " : " + price + " : " + name);
	}
}
public class Static_keyword_16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Mobile obj1 = new Mobile();
		obj1.brand = "Apple";
		obj1.price = 1500;
		//obj1.name = "SmartPhone"; // It should be accessed in a static way means by using class name
		Mobile.name = "SmartPhone";
		
		Mobile obj2 = new Mobile();
		obj2.brand = "Samsung";
		obj2.price = 1700;
		//obj2.name = "SmartPhone";
		Mobile.name = "SmartPhone";
		
		//obj1.name = "Phone";
		Mobile.name = "Phone";
		
		obj1.show();
		obj2.show();
		
		
	}

}
