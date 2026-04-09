import java.util.Scanner;
public class IPA_12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String s=str.toLowerCase();
		String s1="";
		for(int i=s.length()-1;i>=0;i--)
		{
			s1=s1 +  s.charAt(i);
		}
		System.out.println(s1);
			
	}

}
