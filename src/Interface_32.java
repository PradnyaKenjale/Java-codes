
interface A11
{
	//Interface is not a class, this is the main difference between interface and abstract class
	// By default every method in the interface is public abstract
	// Even if you dont mention they are public abstract
	// All the variables inside interface are bydefault final and static
	// Interface dont have their own memory
	
	// In abstract class we can extend only one class
	// In interface one class can implements multiple interfaces
	// We can extend interface, support inheritance
	
	// class - class -> extends
	// class - interface ->implements
	//interface - interface -> extends
	
	int age = 44;
	String area = "Mumbai";
	void show();
	void config();	
}

interface X
{
	void run();
}

interface Y extends X
{
	
}

class B11 implements A11,Y
{
	public void show()
	{
		System.out.println("in show");
	}
	public void config()
	{
		System.out.println("in config");
	}
	public void run()
	{
		System.out.println("running..");
	}
	
}


public class Interface_32 {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
	    // When we have class has only abstract methods then the alternative for this is Interface
		
		A11 obj;
		obj = new B11();
		obj.show();
		obj.config();
		
		System.out.println(A11.area);
	}

}
