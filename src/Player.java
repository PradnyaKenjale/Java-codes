import java.util.Scanner;
public class Player {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Universit[] arr=new Universit[4];
		for(int i=0;i<arr.length;i++)
		{
			int a=sc.nextInt(); sc.nextLine();
			String b=sc.nextLine();
			int c=sc.nextInt(); sc.nextLine();
			String d=sc.nextLine(); 
			String e=sc.nextLine(); 
			arr[i]=new Universit(a,b,c,d,e);
		}
		
		String PT1=sc.nextLine();
		String MT1=sc.nextLine();
		
		int res=low(arr,PT1);
		if(res>0)
			System.out.println(res);
		else
			System.out.println("No available university");
		
		Universit[] res2=desc(arr,MT1);
		if(res2!=null)
		{
			for(int i=0;i<res2.length;i++)
			{
				System.out.println(res2[i].getid());
			}
		}
		else
		{
			System.out.println("No available university");
		}
	}
	static int low(Universit[] arr,String PT1)
	{
		int count = 0;
		Universit temp = null;
		for (int i = 0; i < arr.length; i++) {
		if (arr[i].getPT().equalsIgnoreCase(PT1)) 
		{
		count++;
		}
		}
		Universit[] newheadset = new Universit[count];
		int k=0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].getPT().equalsIgnoreCase(PT1)) 
			{
			newheadset[k] = arr[i];
			k++;
			}
			}
			for (int i = 0; i < newheadset.length; i++) {
			for (int j = i + 1; j < newheadset.length; j++) {
			if (newheadset[i].getruns()>newheadset[j].getruns()) {
			temp = newheadset[i];
			newheadset[i] = newheadset[j];
			newheadset[j] = temp;
			}
			}
			}
			if(count>0){
			return newheadset[0].getruns();
			}
			else{
			return 0;
			}


	}
	
	static Universit[] desc(Universit[] arr,String MT1)
	{
		int count1 = 0;
		Universit temp1 = null;
		for (int i = 0; i < arr.length; i++) 
		{
			if (arr[i].getMT().equalsIgnoreCase(MT1)) 
			{
				count1++;
			}
		}
		Universit[] newheadset1 = new Universit[count1];
		int k=0;
		for (int i = 0; i < arr.length; i++) 
		{
			if (arr[i].getMT().equalsIgnoreCase(MT1)) 
			{
			newheadset1[k] = arr[i];
			k++;
			}
		}
			for (int i = 0; i < newheadset1.length; i++)
			{
			for (int j = i + 1; j < newheadset1.length; j++)
			{
			if (newheadset1[i].getid()<newheadset1[j].getid())
			{
				temp1 = newheadset1[i];
				newheadset1[i] = newheadset1[j];
				newheadset1[j] = temp1;
			}
			}
			}
			if(count1>0)
			{
				return newheadset1;
			}
			else
			{
				return null;
			}


	}


}

class Universit
{
	int id;
	String name;
	int runs;
	String PT;
	String MT;
	
	public Universit(int id,String name,int runs,String PT,String MT)
	{
		this.id=id;
		this.name=name;
		this.runs=runs;
		this.PT=PT;
		this.MT=MT;
	}
	
	public int getid()
	{
		return id;
	}
	public String getname()
	{
		return name;
	}
	public int getruns()
	{
		return runs;
	}
	public String getPT()
	{
		return PT;
	}
	public String getMT()
	{
		return MT;
	}
}

//11
//Sachin
//100
//International
//One day
//12
//Shewag
//133
//International
//Test
//13
//Varun
//78
//State
//Test
//14
//Ashwin
//67
//State
//One day
//State
//One day
