import java.util.Scanner;
public class IPA1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// take number
		// if count of even number is greater than 3 the print count
		// else it is not valid number
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int count=0;
		while(num>0)
		{
			int rem=num%10;
			if(rem%2==0)
			{
				count++;
			}
			num=num/10;
		}
		if(count>3)
		{
			System.out.println(count);
		}
		else
		{
			System.out.println("Not valid number");
		}
	}

}
