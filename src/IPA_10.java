import java.util.Scanner;
public class IPA_10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
//		for(int i=0;i<str.length();i++)
//		{
//			int flag=0;
//			for(int j=0;j<str.length();j++)
//			{
//				if(str.charAt(i)==str.charAt(j) && i!=j)
//				{
//					flag=1;
//					break;
//				}
//			}
//			if(flag==0)
//			{
//				System.out.print(str.charAt(i));
//			}
//			
//		}
		
		
		
		
		char ch=sc.next().charAt(0);
		int flag=0;
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)==ch)
			{
				flag=1;
				System.out.println(i);
				break;
			}
		}
		if(flag==0)
		{
			System.out.println("NA");
		}
		
		
		
		

	}

}
