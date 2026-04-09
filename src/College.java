import java.util.Scanner;
public class College {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		Institution[] arr=new Institution[4];
		for(int i=0;i<arr.length;i++)
		{
			int a=sc.nextInt(); sc.nextLine();
			String b=sc.nextLine();
			int c=sc.nextInt();
			int d=sc.nextInt(); sc.nextLine();
			String e=sc.nextLine();
			arr[i]=new Institution(a,b,c,d,e);
		}
		String loc1=sc.nextLine();
		String n1=sc.nextLine();
		int res=findn(arr,loc1);
		if(res>0)
		{
			System.out.println(res);
		}
		else
			System.out.println("There are no cleared students in this particular location");
		Institution res1=findg(arr,n1);
		if(res1!=null)
		{
			System.out.println(res1.getn()+"::"+res1.getgrade());
		}
		else
		{
			System.out.println("No Institute is available with the specified name");
		}
		
	}
	
	public static int findn(Institution[] arr,String loc1)
	{
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getloc().equalsIgnoreCase(loc1))
			{
				sum=sum+arr[i].getnclear();
			}
		}
		return sum;
	}
	public static Institution findg(Institution[] arr,String n1)
	{
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getn().equalsIgnoreCase(n1))
			{
				int rate=(arr[i].getnplaced()*100)/arr[i].getnclear();
				if(rate>=80)
				{
					arr[i].setgrade("A");
				}
				else
				{
					arr[i].setgrade("B");
				}
				return arr[i];
			}
		}
		return null;
	}
}

class Institution
{
	int id;
	String n;
	int nplaced;
	int nclear;
	String loc;
	String grade;
	
	public Institution(int id,String n,int nplaced,int nclear,String loc)
	{
		this.id=id;
		this.n=n;
		this.nplaced=nplaced;
		this.nclear=nclear;
		this.loc=loc;
	}
	
	public int getid()
	{
		return id;
	}
	public String getn()
	{
		return n;
	}
	public int getnplaced()
	{
		return nplaced;
	}
	public int getnclear()
	{
		return nclear;
	}
	public String getloc()
	{
		return loc;
	}
	
	public String getgrade()
	{
		return grade;
	}
	
	public void setgrade(String grade)
	{
		this.grade=grade;
	}
	
	
}
