import java.util.Scanner;
public class IPA_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		str=str.toLowerCase();

		String res ="";
		for(int i=str.length()-1;i>=0;i--)
		{
			res= res+ str.charAt(i);
		}
		System.out.println(res);
	}
}

