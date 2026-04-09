
// Every class in java extends the object class
class A extends Object
{
	public A()
	{
		super();      // by default
		System.out.println("in A");
	}
}

class B extends A
{
	public B()
	{
		super();  //default
		System.out.println("in B");
	}
	public B(int n)
	{
		this();
		System.out.println("in int B");
	}
}
public class Super_20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B obj = new B(5);
	}

}
