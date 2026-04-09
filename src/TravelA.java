import java.util.*;

public class TravelA {
	
	public static void main(String[] args)
	{
		Scanner sc =new Scanner(System.in);
		Travel[] arr=new Travel[4];
		for(int i=0;i<arr.length;i++)
		{
			int a=sc.nextInt(); sc.nextLine();
			String b =sc.nextLine();
			String c=sc.nextLine();
			int d =sc.nextInt();
			boolean e =sc.nextBoolean(); sc.nextLine();
			arr[i] = new Travel(a,b,c,d,e);
		}
		int r=sc.nextInt();sc.nextLine();
		String pt=sc.nextLine();
		
		int res =High(arr);
		System.out.println(res);
		
		Travel res1=Flight(arr,r,pt);
		if(res1!=null)
			System.out.println(res1.getn()+":"+res1.getpa());
	}
	
	public static int High(Travel[] arr)
	{
		int max=arr[0].getprice();
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getprice()>max)
			{
				max=arr[i].getprice();
			}
		}
		if(max>0)
		return max;
		else
		return 0;
	}
	
	public static Travel Flight(Travel[] arr,int r,String pt)
	{
		
		for (int i=0;i<arr.length;i++)
		{
			if(arr[i].getflight()==true)
			{
			if(arr[i].getno()==r && arr[i].getpa().equalsIgnoreCase(pt))
			{
				return arr[i];
			}
			}
		}
		return null;
	}

}

class Travel{
	int no;
	String n;
	String pa;
	int price;
	boolean flight;
	
	public Travel(int no,String n,String pa,int price,boolean flight)
	{
		this.no =no;
		this.n=n;
		this.pa=pa;
		this.price=price;
		this.flight=flight;
	}
	public int getno()
	{
		return no;
	}
	
	public String getn()
	{
		return n;
	}
	public String getpa()
	{
		return pa;
	}
	
	public int getprice()
	{
		return price;
	}
	
	public boolean getflight()
	{
		return flight;
	}
	
	
}
