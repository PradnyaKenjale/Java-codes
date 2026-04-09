import java.util.*;
public class PRA1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		int count=0;
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(Character.isUpperCase(ch))
				count++;
		}
		if(count>5)
			System.out.println("valid");
		else
			System.out.println("Not valid");
	}

}
