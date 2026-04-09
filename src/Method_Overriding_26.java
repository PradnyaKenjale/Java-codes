
class AA
{
	public void show()
	{
		System.out.println("in A show");
	}
	public void config()
	{
		System.out.println("in A config");
	}
	
}
class BB extends AA
{
	public void show()
	{
		System.out.println("in B show");
	}
}
public class Method_Overriding_26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BB obj = new BB();
		obj.show();
		obj.config();
	}

}
