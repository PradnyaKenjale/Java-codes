import java.util.Scanner;
public class Inventory_Solution {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		Inventory[] arr=new Inventory[4];
		for(int i=0;i<arr.length;i++)
		{
			int a=sc.nextInt(); sc.nextLine();
			int b=sc.nextInt(); sc.nextLine();
			int c=sc.nextInt(); sc.nextLine();
			int d=sc.nextInt(); sc.nextLine();
			arr[i]=new Inventory(a,b,c,d);
		}
		int l=sc.nextInt();
		Inventory[] res=replenish(arr,l);
		for(int i=0;i<res.length;i++)
		{
			if(res[i].getthre()>75)
			{
				System.out.println(res[i].getid() + " Critical Filling");
			}
			else if(res[i].getthre()>=50 && res[i].getthre()<=75)
			{
				System.out.println(res[i].getid() + " Moderate Filling");
			}
			else
			{
				System.out.println(res[i].getid() + " Non Critical Filling");
			}
		}
	
	}
	public static Inventory[] replenish(Inventory[] arr,int l)
	{
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getthre()<=l)
			{
				count++;
			}
		}
		
		Inventory[] arr1=new Inventory[count];
		int k=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getthre()<=l)
			{
				arr1[k]=arr[i];
				k++;
			}
		}
		
		return arr1;
	}
}

class Inventory
{
	int id;
	int maxq;
	int currq;
	int thre;
	public Inventory(int id,int maxq,int currq,int thre)
	{
		this.id=id;
		this.maxq=maxq;
		this.currq=currq;
		this.thre=thre;
	}
	
	public int getid()
	{
		return id;	
	}
	public int getmaxq()
	{
		return maxq;	
	}
	public int getcurrq()
	{
		return currq;	
	}
	public int getthre()
	{
		return thre;	
	}	
}

//1
//100
//50
//50
//2
//200
//60
//40
//3
//150
//35
//45
//4
//80
//45
//40
//45
