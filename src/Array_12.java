
public class Array_12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//int nums[] = {3,7,2,4};
		int nums[] = new int[4];
		nums[0]= 4;
		nums[1]= 8;
		nums[2]= 3;
		nums[3]= 9;
		// By default all the elements will be 0
		
		System.out.println(nums[1]);
		
		for(int i=0; i<nums.length;i++)
		{
			System.out.println(nums[i]);
		}
		
		//------------------Multidimensional array-----------------
		
		int num1[][] = new int[3][4];
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<4;j++)
			{
				System.out.print(num1[i][j] + " ");
			}
			System.out.println();
		}
		
		
		//-----------------Enhanced for loop-----------------------------
		
		for(int n[]: num1)
		{
			for(int m: n)
			{
				System.out.print(m + " ");
			}
			System.out.println();
		}

	}

}
