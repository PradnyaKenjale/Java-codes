import java.util.Scanner;
public class IPA_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//print vowels and consonent count
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		int v=0;
		int c=0;
		
		for(int i=0;i<str.length();i++)
		{
			if(Character.isLetter(str.charAt(i)))
			{
			char ch=str.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'||
					ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
			{
				v++;
			}
			else
				c++;
		}
		}
		
		System.out.println("Vowels "+v);
		System.out.println("Consonent "+c);
		
	}

}
