import java.util.Scanner;
public class University_solution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		University[] arr=new University[4];
		for(int i=0;i<arr.length;i++)
		{
			int a=sc.nextInt(); sc.nextLine();
			String b=sc.nextLine();
			String c=sc.nextLine();
			double d=sc.nextDouble(); sc.nextLine();
			boolean e=sc.nextBoolean(); sc.nextLine();
			arr[i]=new University(a,b,c,d,e);
		}
		
		String l=sc.nextLine();
		double r=sc.nextDouble();
		
		int res=getcount(arr,l,r);
		if(res>0)
			System.out.println(res);
		else
			System.out.println("No available university");
	}
	static int getcount(University[] arr,String l,double r)
	{
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getinnov()==true)
			{
				if(arr[i].getloc().equalsIgnoreCase(l) && arr[i].getrate()>=3)
				{
					count++;
				}
			}
		}
		return count;
	}

}

class University
{
	int id;
	String name;
	String loc;
	double rate;
	boolean innov;
	
	public University(int id,String name,String loc,double rate,boolean innov)
	{
		this.id=id;
		this.name=name;
		this.loc=loc;
		this.rate=rate;
		this.innov=innov;
	}
	
	public int getid()
	{
		return id;
	}
	public String getname()
	{
		return name;
	}
	public String getloc()
	{
		return loc;
	}
	public double getrate()
	{
		return rate;
	}
	public boolean getinnov()
	{
		return innov;
	}
}
