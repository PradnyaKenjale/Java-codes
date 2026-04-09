import java.util.*;
public class PRA2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
//		input: CHNRES
//		output: SER
		
		String str=sc.nextLine();
		String res="";
		
		if(str.substring(0,3).equals("CHN"))
		{
			for(int i=str.length()-1;i>=3;i--)
			{
				res=res+str.charAt(i);
			}
			System.out.println(res);
		}
		else
			System.out.println("NA");
	}

}
