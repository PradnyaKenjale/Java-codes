import java.util.*;
public class PRA9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
//		String str=sc.nextLine();
//		String rev="";
//		for(int i=str.length()-1;i>=0;i--)
//		{
//		rev=rev+str.charAt(i);	
//		}
//		if(str.equals(rev))
//			System.out.println(true);
		
//		ambstrong
		
//		int n=sc.nextInt();
//		int cube=0;
//		int m=n;
//		
//		while(n>0)
//		{
//			int rem=n%10;
//			cube=cube+(rem*rem*rem);
//			n=n/10;
//			
//		}
//		if(m==cube)
//			System.out.println("ambstrong");
		
//      reverse
		
//		int n=sc.nextInt();
//		int rev=0;
//		while(n>0)
//		{
//			rev=n%10+rev*10;
//			n=n/10;
//		}
//		System.out.println(rev);
		
		//sum of digits
		
		int n=sc.nextInt();
		int sum=0;
		while(n>0)
		{
			int rem=n%10;
			sum=sum+rem;
			n=n/10;
		}
		System.out.println(sum);
	}

}
