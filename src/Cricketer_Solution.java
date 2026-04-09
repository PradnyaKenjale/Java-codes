import java.util.Scanner;
public class Cricketer_Solution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		Cricketer[] arr=new Cricketer[num];;
		
		for(int i=0;i<num;i++)
		{
			int a=sc.nextInt();sc.nextLine();
			int b=sc.nextInt();sc.nextLine();
			int c=sc.nextInt();sc.nextLine();
			String d=sc.nextLine();
			String e=sc.nextLine();
			arr[i] =new Cricketer(a,b,c,d,e);
		}
		int id=sc.nextInt();
		Cricketer player1= minmatchPlay(arr);
		System.out.println(player1.getcricketerId());
		System.out.println(player1.getmatchesPlayed());
		
		Cricketer player2=search(arr,id);
		if(player2!=null)
		{
			System.out.println(player2.getcricketerId());
			System.out.println(player2.getcricketerName());
		}
		else
		{
			System.out.println("No such cricketer");
		}
		
	
		
	}
	
	static Cricketer minmatchPlay(Cricketer[] arr)
	{
		int min=arr[0].getmatchesPlayed();
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i].getmatchesPlayed()<min)
			{
				min=arr[i].getmatchesPlayed();
			}
		
		}
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getmatchesPlayed()==min)
				return arr[i];
		}
		return null;
	}
	
	static Cricketer search(Cricketer[] arr,int id)
	{
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getcricketerId()==id)
			{
				return arr[i];
			}
		}
		return null;
	}
	
	

}

class Cricketer
{
	int cricketerId;
	int matchesPlayed;
	int totalRuns;
	String cricketername;
	String team;
	
	public Cricketer(int cricketerId,int matchesPlayed,int totalRuns,String cricketername,String team)
	{
		this.cricketerId=cricketerId;
		this.matchesPlayed=matchesPlayed;
		this.totalRuns=totalRuns;
		this.cricketername=cricketername;
		this.team=team;
	}
	
	public int getcricketerId()
	{
		return cricketerId;
	}
	public void setcricketerid(int cricketerId)
	{
		this.cricketerId=cricketerId;
	}
	
	public int getmatchesPlayed()
	{
		return matchesPlayed;
	}
	public void setmatchesPlayed(int matchesPlayed)
	{
		this.matchesPlayed=matchesPlayed;
	}
	
	public int gettotalruns()
	{
		return totalRuns;
	}
	public void settotalRuns(int totalRuns)
	{
		this.totalRuns=totalRuns;
	}
	public String getcricketerName()
	{
		return cricketername;
	}
	public void setcricketerName(String cricketerName)
	{
		this.cricketername=cricketername;
	}
	public String getteam()
	{
		return team;
	}
	public void setteam(String team)
	{
		this.team=team;
	}
	
	
	
}