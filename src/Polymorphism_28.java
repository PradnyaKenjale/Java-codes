
//class AAA
//{
//	public void show()
//	{
//		System.out.println("in A show");
//	}
//}
//
//class BBB extends AAA
//{
////	public void show()
////	{
////		System.out.println("in B show");
////	}
//}
//public class Polymorphism_28 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
////		BBB obj = new BBB();
////		obj.show();
//		
//		AAA obj = new BBB();
//		obj.show();
//		
//		
//
//	}
//}



class AAA
{
	public void show()
	{
		System.out.println("in A show");
	}
}

class BBB extends AAA
{
	public void show()
	{
		System.out.println("in B show");
	}
}

class CCC extends AAA
{
	public void show()
	{
		System.out.println("in C show");
	}
}


public class Polymorphism_28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

// Dynamic method Dispatch --> It is only possible when we have inheritance
//		AAA obj = new BBB();
//		obj.show();
		
//		or
		
		AAA obj = new AAA();
		obj.show();
		
		obj = new BBB();
		obj.show();
		
		obj = new CCC();
		obj.show();

	}

}

