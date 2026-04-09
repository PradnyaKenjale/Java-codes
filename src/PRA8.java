import java.util.*;
public class PRA8 {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int n=4;
		String[] words=new String[4];
		for(int i=0;i<n;i++)
		{
			words[i]=sc.nextLine();
		}
		
		
		String res=first(words);
		System.out.println(res);
		
		
	}
	
	public static boolean Palindrome(String str)
	{
		int start=0;
		int end=str.length()-1;
		
		while(start<end)
		{
			if(str.charAt(start)==str.charAt(end))
			{
				start++;
				end--;
			}
			else
				return false;
		}
		return true;
		
	}
	
	public static String first(String[] words)
	{
		for(String str:words)
		{
			boolean res=Palindrome(str);
			if(res==true)
				return str;
			
		}
		return "";
	}
}
