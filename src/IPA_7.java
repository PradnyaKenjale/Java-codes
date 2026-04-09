import java.util.Scanner;
public class IPA_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] arr=new int[5];
		int odd=0;
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2!=0) 
			{
				odd=odd+arr[i];
			}
		}
		if(odd>8)
		{
			System.out.println(odd);
		}
		else
		{
			System.out.println("NA");
		}
	}

}
