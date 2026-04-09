import java.util.Scanner;
public class IPA_13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Perfect square
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			int sq=i*i;
			if(sq==n)
			{
				System.out.println("True");
			}
		}
	}

}
