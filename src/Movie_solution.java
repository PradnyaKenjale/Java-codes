import java.util.Scanner;
public class Movie_solution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Movie[] arr=new Movie[4];
		for(int i=0;i<4;i++)
		{
			int a=sc.nextInt(); sc.nextLine();
			String b=sc.nextLine();
			int c=sc.nextInt(); sc.nextLine();
			int d=sc.nextInt(); sc.nextLine();
			arr[i]=new Movie(a,b,c,d);
		}
		String di=sc.nextLine();
		int r=sc.nextInt();
		int bud=sc.nextInt();
		
		int ans=avgbudget(arr,di);
		if(ans>0)
		System.out.println(ans);
		else
		System.out.println("Sorry");
		
		Movie ans2=getmbyratebudget(arr,r,bud);
		if(ans2!=null)
		System.out.println(ans2.getid());
		else
		System.out.println("Sorry");
				
	}
	
	static int avgbudget(Movie[] arr,String di)
	{
		int avg=0;
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getdirect().equalsIgnoreCase(di))
			{
				avg=avg+arr[i].getbudget();
				count++;
			}
		}
		avg=avg/count;
		return avg;
	}
	
	static Movie getmbyratebudget(Movie[] arr,int r,int bud)
	{
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getrate()==r && arr[i].getbudget()==bud && bud%r==0)
			{
				return arr[i];
			}
		}
		return null;
	}
		
}

class Movie
{
	int id;
	String direct;
	int rate;
	int budget;
	
	public Movie(int id,String direct,int rate,int budget)
	{
		this.id=id;
		this.direct=direct;
		this.rate=rate;
		this.budget=budget;
	}
	
	public int getid()
	{
		return id;
	}
	public void setid(int id)
	{
		this.id=id;
	}
	
	public String getdirect() 
	{
		return direct;
	}
	public void setdirect(String direct)
	{
		this.direct=direct;
	}
	public int getrate()
	{
		return rate;
	}
	public void setrate(int rate)
	{
		this.rate=rate;
	}
	public int getbudget()
	{
		return budget;
	}
	public void setbudget(int budget)
	{
		this.budget=budget;
	}
}