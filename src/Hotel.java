import java.util.Scanner;

public class Hotel{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Hotel1[] arr=new Hotel1[4];
		for(int i=0;i<arr.length;i++)
		{
			int a=sc.nextInt(); sc.nextLine();
			String b=sc.nextLine();
			String c=sc.nextLine();
			int d=sc.nextInt(); sc.nextLine();
			String e=sc.nextLine();
			double f=sc.nextDouble(); sc.nextLine();
			arr[i]=new Hotel1(a,b,c,d,e,f);
		}
		String str=sc.nextLine();
		String w=sc.nextLine();
		int res=noroomb(arr,str);
		if(res>0)
			System.out.println(res);
		else
			System.out.println("No");
		
		Hotel1 res1=sbyw(arr,w);
		if(res1!=null)
			System.out.println(res1.getid());
		else
			System.out.println("No");
	}
	
	static int noroomb(Hotel1[] arr,String str)
	{
	int t=0;
		for(int i=0;i<arr.length;i++)
		{
			String ss=arr[i].getddd().substring(3,6);
			System.out.println(ss);
			boolean bb=ss.equalsIgnoreCase(str);
			System.out.println(bb);
			if(bb==true)
			{
				t=t+arr[i].getroomb();	
				System.out.println(arr[i].getroomb());
			}
			
		}
		return t;
	}
	
	public static Hotel1 sbyw(Hotel1[] arr,String w) 
	{
		int count = 0;
		Hotel1 temp = null;
		for (int i = 0; i < arr.length; i++) 
		{
		if (arr[i].getwifi().equalsIgnoreCase(w)) 
		{
		count++;
		}
		}
		Hotel1[] newheadset = new Hotel1[count];
		int k=0;
		for (int i = 0; i < arr.length; i++)
		{
			if (arr[i].getwifi().equalsIgnoreCase(w))
			{
			newheadset[k] = arr[i];
			k++;
			}
		}
			for (int i = 0; i < newheadset.length; i++) {
			for (int j = i + 1; j < newheadset.length; j++) {
			if (newheadset[i].gettbill()<newheadset[j].gettbill()) {
			temp = newheadset[i];
			newheadset[i] = newheadset[j];
			newheadset[j] = temp;
			}
			}
			}
			if(count>0){
			return newheadset[1];
			}
			else
			{
			return null;
			}


	}
}
	
class Hotel1
{
	int id;
	String n;
	String ddd;
	int roomb;
	String wifi;
	double tbill;
	
	public Hotel1(int id,String n,String ddd,int roomb,String wifi,double tbill)
	{
		this.id=id;
		this.n=n;
		this.ddd=ddd;
		this.roomb=roomb;
		this.wifi=wifi;
		this.tbill=tbill;
	}
	
	public int getid()
	{
		return id;
	}
	public String getn()
	{
		return n;
	}
	public String getddd()
	{
		return ddd;
	}
	public int getroomb()
	{
		return roomb;
	}
	public String getwifi()
	{
		return wifi;
	}
	public double gettbill()
	{
		return tbill;
	}

}

