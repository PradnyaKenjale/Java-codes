
@FunctionalInterface
interface X11
{
	void show();
}

//class Y11 implements X11
//{
//	public void show()
//	{
//		System.out.println("in show");
//	}
//}

public class Functional_interface_35 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		X11 obj = new X11()
		{
			public void show()
			{
				System.out.println("in show");
			}
		};
		obj.show();
	}

}
