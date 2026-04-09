
class Human
{
//	private int age =11;
//	private String name ="navin";

// We are encapsulating data in methods is called encapsulation
	
	private int age;
	private String name;
	
	public void setAge(int a)
	{
		age = a;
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
public class Encapsulation_18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Human obj = new Human();
		
		obj.setAge(30);
		obj.setName("Reddy");
		
		//System.out.println(obj.name);  cant access private variable directly
		System.out.println(obj.getAge() + " : " + obj.getName());
		
	}

}
