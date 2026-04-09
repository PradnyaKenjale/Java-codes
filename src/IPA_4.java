import java.util.Scanner;
public class IPA_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		int letter=0;
		int space=0;
		for(int i=0;i<str.length();i++)
		{
			if(Character.isLetter(str.charAt(i)))
			{
				letter++;
			}
			else if(str.charAt(i)==' ')
			{
				space++;
			}
		}
		System.out.println("Letter "+letter);
		System.out.println("Space "+space);
		
	}

}
























































