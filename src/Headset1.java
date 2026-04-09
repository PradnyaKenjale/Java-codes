import java.util.*;
public class Headset1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Headsets[] arr=new Headsets[4];
		for(int i=0;i<arr.length;i++)
		{
			String a=sc.nextLine();
			String b=sc.nextLine();
			int c=sc.nextInt();
			boolean d=sc.nextBoolean(); sc.nextLine();
			arr[i]=new Headsets(a,b,c,d);
		}
		
		String s=sc.nextLine();
		
		int res1=Total(arr,s);
		System.out.println(res1);
		
		Headsets res2=Findsp(arr);
		if(res2!=null)
		{
			System.out.println(res2.n);
			System.out.println(res2.price);
			
		}
	}
	
	public static int Total(Headsets[] arr, String s)
	{
		int t=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].b.equalsIgnoreCase(s))
				t=t+arr[i].price;
		}
		return t;
	}
	
	public static Headsets Findsp(Headsets[] arr)
	{
		int count=0;
		Headsets temp=null;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].avi==true)
				count++;
		}
		
		Headsets[] arr1=new Headsets[count];
		int k=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].avi==true)
			{
				arr1[k]=arr[i];
				k++;
			}
		}
		
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=i+1;j<arr1.length;j++)
			{
				if(arr1[i].price>arr1[j].price)
				{
					temp =arr1[i];
					arr1[i]=arr1[j];
					arr1[j]=temp;
				}
			}
		}
		if(count>0)
			return arr1[1];
		else
			return null;
	}

}

class Headsets
{
	String n;
	String b;
	int price;
	boolean avi;
	
	public Headsets(String n,String b,int price,boolean avi)
	{
		this.n=n;
		this.b=b;
		this.price=price;
		this.avi=avi;
	}
}
