
public class If_else_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=18;
		
		if(true)
		System.out.println("Hello");
		
		System.out.println("Bye");

		// If else
		
		int y =28;
		if(y>10 && y<=20)
			System.out.println("Hello");
		else
			System.out.println("Bye");
		
		//-------If else---------------
		
		int a=8;
		int b=7;
		if(a>b)
		{
			System.out.println(a);
			System.out.println("Thank you");
		}
		else
			System.out.println(y);
		
		
		//-------------Greater among three numbers----------------
		int p=8;
		int q=10;
		int r=3;
		
		if(p>q && p>r)
			System.out.println(p);
		else if(q>p && q>r)
			System.out.println(q);
		else
			System.out.println(r);
		
		//------------------Ternary operator--------------------
		
		int n=5;
		int result =0;
		result = n%2==0 ? 10 : 20;
		System.out.println(result);		
	}

}
