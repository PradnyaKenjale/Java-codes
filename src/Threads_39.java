
class Abc extends Thread
{
	public void run()
	{
		for(int i=0;i<=100;i++)
		{
			System.out.println("hi");
		}
	}
}

class Xyz extends Thread
{
	public void run()
	{
		for(int i=0;i<=100;i++)
		{
			System.out.println("hello");
		}
	}
}
public class Threads_39 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// In every thread you need to have a run method
		
		Abc obj1 = new Abc();
		Xyz obj2 = new Xyz();
		
		obj2.setPriority(Thread.MAX_PRIORITY);
		
		obj1.start();
		obj2.start();
	}

}
