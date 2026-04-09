class Calculato
{
	public int add1(int n1, int n2, int n3) 
	{
		return n1+n2+n3;
	}
	public int add1(int n1, int n2) 
	{
		return n1+n2;
	}
	public double add1(double n1, int n2) 
	{
		return n1+n2;
	}
}
public class Method_overloading_11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Calculato obj = new Calculato();
		int r1 = obj.add1(3, 4);
		System.out.println(r1);
	}

}
