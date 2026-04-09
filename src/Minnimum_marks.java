import java.util.*;
public class Minnimum_marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt(); sc.nextLine();
		Student1[] arr=new Student1[n];
		for(int i=0;i<n;i++)
		{
			int a=sc.nextInt();sc.nextLine();
			String b=sc.nextLine();
			float c=sc.nextFloat();
			arr[i]=new Student1(a,b,c);
		}
		float res =minMarks(arr);
		System.out.println(res);

	}
	public static float minMarks(Student1[] arr)
	{
		float min=arr[0].getm();
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i].getm()<min)
			{
				min=arr[i].getm();
			}
		}
		return min;
	}

}

class Student1
{
	int id;
	String n;
	float m;
	
	public Student1(int id,String n,float m)
	{
		this.id=id;
		this.n=n;
		this.m=m;
	}
	
	public int getid()
	{
		return id;
	}
	
	public String getn()
	{
		return n;
	}
	
	public float getm()
	{
		return m;
	}
}
