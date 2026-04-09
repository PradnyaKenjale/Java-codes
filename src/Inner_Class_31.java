
class A1
{
	int age;
	
	public void show()
	{
		System.out.println("in show");
	}
	
	// We can make inner class static
	// *** If we want to implement interface and abstract class only once you can use anonymous inner class
	static class B
	{
		public void config()
		{
			System.out.println("in config");
		}
	}
}
public class Inner_Class_31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// *** Anonymous inner class
//		A1 obj = new A1()
//		{
//			
//		};
		A1 obj = new A1();
		obj.show();
		
		//A1.B obj1 = obj.new B();
		// For static inner class
		A1.B obj1 = new A1.B();
		obj1.config();
	}

}
