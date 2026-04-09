import java.util.Scanner;
public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String[] arr=new String[2];
		arr[0]="04-Feb-2022";
		arr[1]="09-may-2022";
		boolean s=arr[0].substring(3,6).equalsIgnoreCase("may");
		System.out.println(s);
		
	}

}
