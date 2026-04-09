import java.util.*;
public class PRA4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String[] arr=str.split(" ");
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			String s=arr[i];
			char ch=s.charAt(0);
//			char ch=arr[i].charAt(0);
			if(ch=='a'|| ch=='e' || ch=='i' || ch=='o' || ch=='u')
			{
				count++;
			}
		}
		if(count>3)
			System.out.println(count);
	}

}
