import java.util.Scanner;
public class IPA_14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String[] str1= {"a","e","i","o","u"};
		for(int i=0;i<str1.length;i++)
		{
			if(str.contains(str1[i]))
			{
				System.out.println(str1[i]);
				break;
			}
		}
		
////		String str=sc.nextLine();
//		String[] a= {"a","e","i","o","u"};
//		for(int i=0;i<a.length;i++)
//		{
//			if(str.contains(a[i]))
//			{
//				System.out.println(a[i]);
//				break;
//			}
//		}
		
	}
}
