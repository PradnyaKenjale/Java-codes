import java.util.Scanner;
public class IPA_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String[] arr= {"a","e","i","o","u"};
		
		for(int i=0;i<arr.length;i++)
		{
			if(str.contains(arr[i]))
			{
				System.out.println(arr[i]);
				break;
			}
		}
	}

}
























//String str=sc.nextLine();
//String[] a= {"a","e","i","o","u"};
//for(int i=0;i<a.length;i++)
//{
//	if(str.contains(a[i]))
//	{
//		System.out.println(a[i]);
//		break;
//	}
//}