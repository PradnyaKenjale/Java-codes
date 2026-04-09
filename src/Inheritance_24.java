
// Multilevel Inheritance
public class Inheritance_24 
{
	public static void main(String[] args)
	{
		//Inheritance_Calc1_22 obj = new Inheritance_Calc1_22();
		//Inheritance_AdvCalc_23 obj =new Inheritance_AdvCalc_23();
		Inheritance_VAdvCalc_25 obj = new Inheritance_VAdvCalc_25();
		int r1 = obj.add(4, 5);
		int r2 = obj.sub(7, 3);
		int r3 = obj.multi(5, 3);
		int r4 = obj.div(15, 4);
		double r5 = obj.power(4, 2);
		
		System.out.println(r1 + " " + r2 + " " + r3 + " " + r4 + " " + r5);
	}

}
