
class Human1
{
	private int age																																															; //0 null random garbage value
	private String name;
	
	// Constructor is a method. It has a same name as class name. It doesnt have return type.
	// Every time the new object is created constructor is called
	public Human1()     //default
	{
		age = 12;
		name = "John";
		System.out.println("in constructor");
	}
	
	public Human1(int a, String n)  //parameterized
	{
		age = a;
		name = n;
	}
	
	public void setAge(int age)
	{
		// this is a keyword which represents current obj, Refers to the current obj
		// Means the object which is calling the method
		this.age = age;
	}
	
	public void setName(String n)
	{
		name = n;
	}
	

	public int getAge()
	{
		return age;
	}
	
	public String getName()
	{
		return name;
	}

}
public class This_keyword_19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Human1 obj = new Human1();
		Human1 obj1 = new Human1(18, "Navin"); 
		
		obj1.setAge(30);
//		obj.setName("Reddy");
		System.out.println(obj.getName() + " : " + obj.getAge());
		System.out.println(obj1.getName() + " : " + obj1.getAge());
	}

}
