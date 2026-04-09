
class X1
{
	public void showX()
	{
		System.out.println("in X show");
	}
}

class Y1 extends X1
{
	@Override	// It tells what wrong we have done, we can solve the problem at compile time
	public void showX()
	{
		System.out.println("in Y show");
	}
}
public class Annotation_34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Y1 obj = new Y1();
		obj.showX();
	}

}
