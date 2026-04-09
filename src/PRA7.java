import java.util.*;

public class PRA7
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
//		if(n==0 || n==1)
//			System.out.println("Not prime");
//		else
//		{
		for(int i=1;i<=n;i++)
			{
				if(n%i==0)
					count++;
			}
			if(count==2)
				System.out.println("Prime number");
			else
				System.out.println("Not prime");
//		}
	}
}
