
final class Calculator11
{
	public final void show()
	{
		System.out.println("in Calc Show");
	}
	
	public void add(int a, int b)
	{
		System.out.println(a+b);
	}
}

//class Advanced extends Calculator11
//{
//	
//}
public class Final_Keyword_29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Final keyword can be used with --> variable, method, class
		// After making the class final we cannot do inheritance
		// After making the method final we can stop method overriding
		
		final int num = 8;
		//num = 9;
		System.out.println(num);
		
		Calculator11 obj = new Calculator11();
		obj.show();
		obj.add(4, 5);

	}

}
