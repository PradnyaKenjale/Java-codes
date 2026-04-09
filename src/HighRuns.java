import java.util.*;
public class HighRuns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		Team[] arr=new Team[4];
		for(int i=0;i<arr.length;i++)
		{
			int a=sc.nextInt(); sc.nextLine();
			String b=sc.nextLine();
			String c=sc.nextLine();
			int d=sc.nextInt();
			int e=sc.nextInt(); sc.nextLine();
			
			arr[i]=new Team(a,b,c,d,e);
		}
		
		String f=sc.nextLine();
		int g=sc.nextInt();
		
		int res=Highrun(arr,f,g);
		if(res==0)
		{
			System.out.println("NA");
		}
		else
			System.out.println(res);
		
		
	}
	public static int Highrun(Team[] arr,String f,int g )
	{
		int sum=0; 
		int temp=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].loc.equalsIgnoreCase(f) && arr[i].wic>g)
				temp=arr[i].run;
			    if(sum<temp)
				sum=temp;
		}
		return sum;
	}

}

class Team
{
	int id;
	String n;
	String loc;
	int run;
	int wic;
	
	public Team(int id,String n,String loc,int run,int wic)
	{
		this.id=id;
		this.n=n;
		this.loc=loc;
		this.run=run;
		this.wic=wic;
	}
}
