import java.util.Scanner;
public class IPA_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int num=sc.nextInt();
		int rem=0;
		while(num>0)
		{
			rem=num%10 +rem*10;
			num=num/10;
		}
		System.out.println(rem);
		}

}
