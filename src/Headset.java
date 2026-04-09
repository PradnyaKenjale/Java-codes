import java.util.Scanner;
public class Headset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Head[] arr=new Head[4];
		for(int i=0;i<arr.length;i++)
		{
			String a=sc.nextLine();
			String b=sc.nextLine();
			int c=sc.nextInt();
			boolean d=sc.nextBoolean(); sc.nextLine();
			arr[i]=new Head(a,b,c,d);
		}
		String brand1=sc.nextLine();
		int res=findp(arr,brand1);
		if(res>0)
		{
			System.out.println(res);
		}
		else
		{
			System.out.println("No Headsets available with the given brand");
		}
		
		Head res1=findsmp(arr);
		if(res1!=null)
		{
			System.out.println(res1.getn());
			System.out.println(res1.getp());
		}
		
	}
	public static int findp(Head[] arr,String brand1)
	{
		int t=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getbrand().equalsIgnoreCase(brand1))
			{
				t=t+arr[i].getp();
			}
		}
		return t;
	}
	
	public static Head findsmp(Head[] arr)
	{
		int count=0;
		Head temp=null;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getavi()==true)
			{
				count++;
			}
		}
		
		Head[] arr1=new Head[count];
		int k=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].getavi()==true)
			{
				arr1[k]=arr[i];
				k++;
			}
		}
		
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=i+1;j<arr1.length;j++) 
			{
				if(arr1[i].getp()>arr1[j].getp())
				{
					temp=arr1[i];
					arr1[i]=arr1[j];
					arr1[j]=temp;
				}
			}
		}
		if(count>0)
		{
		return arr1[1];
		}
		else
		{
		return null;
		}
	}

}

class Head
{
	String n;
	String brand;
	int p;
	boolean avi;
	
	public Head(String n,String brand,int p,boolean avi)
	{
		this.n=n;
		this.brand=brand;
		this.p=p;
		this.avi=avi;
	}
	
	public String getn()
	{
		return n;
	}
	public String getbrand()
	{
		return brand;
	}
	public int getp()
	{
		return p;
	}
	public boolean getavi()
	{
		return avi;
	}
	public void setn(String n)
	{
		this.n=n;
	}
}
