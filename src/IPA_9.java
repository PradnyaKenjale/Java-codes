import java.util.Scanner;
public class IPA_9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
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
		System.out.println("Not Found");
		
	}

}






















//String str=sc.nextLine();
//char ch=sc.next().charAt(0);
//int flag=0;
//for(int i=0;i<str.length();i++)
//{
//	if(str.charAt(i)==ch)
//	{
//		flag=1;
//		System.out.println(i);
//		break;
//	}
//	
//}
//if(flag==0)
//{
//	System.out.println("NA");
//}
