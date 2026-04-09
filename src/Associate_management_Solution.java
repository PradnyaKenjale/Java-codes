import java.util.Scanner;
public class Associate_management_Solution {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		int size = sc.nextInt();
		Associate[] arr=new Associate[size];
		for(int i=0;i<arr.length;i++)
		{
			int a =sc.nextInt();
			sc.nextLine();
			String b = sc.nextLine();
			double c= sc.nextDouble();sc.nextLine();
			int d=sc.nextInt();sc.nextLine();
			arr[i]= new Associate(a,b,c,d);
		}
		double score=sc.nextDouble();
		Associate user1=searchByScore(arr,score);
		if(user1==null)
		{
			System.out.println("No found");
		}
		else
		{
			System.out.println(user1.getId());
			System.out.println(user1.name);
			
		}
		
		Associate user2= findAssociateWithMaxExperience(arr);
		System.out.println(user2.getId());
		
	}
	static Associate findAssociateWithMaxExperience(Associate[] arr)
	{
		int max= arr[0].getExperience();
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i].getExperience()>max)
			{
				max=arr[i].getExperience();
			}
		}
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getExperience()==max)
			{
				return arr[i];
			}
		}
		return null;
	}
	
	static Associate searchByScore(Associate[] arr,double score)
	{
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getScore()==score)
			{
				return arr[i];
			}
		}
		return null;
	}
}


//------Step 1--------------
class Associate
{
	int id;
	String name;
	double score;
	int experience;
	
	
	public Associate(int id,String name,double score,int experience )
	{
		this.id=id;
		this.name=name;
		this.score=score;
		this.experience=experience;
	}
	public int getId()
	{
		return id;
	}
	public String getName()
	{
		return name;
	}
	public double getScore()
	{
		return score;
	}
	public int getExperience()
	{
		return experience;
	}
	
	public void setId(int id)
	{
		this.id=id;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public void setScore(double score)
	{
		this.score=score;
	}
	public void setExperience(int experience)
	{
		this.experience=experience;
	}
}
