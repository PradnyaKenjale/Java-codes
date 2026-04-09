
class Stud
{
	// ** Variables belong to class are called as instance variables **
	int rno;
	String name;
	int marks;
}
public class Array_14 {
	
	public static void main(String[] args)

	{
		
		Stud s1 = new Stud();
		s1.rno = 1;
		s1.name = "Pradnya";
		s1.marks = 88;
		
		Stud s2 = new Stud();
		s2.rno = 2;
		s2.name = "Navin";
		s2.marks = 87;
		
		Stud s3 = new Stud();
		s3.rno = 3;
		s3.name = "Harry";
		s3.marks = 86;
		
		//Array of objects
		
		Stud students[] = new Stud[3];
		students[0] = s1;
		students[1] = s2;
		students[2] = s3;
		
//		for(int i=0;i<students.length;i++)
//		{
//			System.out.println(students[i].name + " : " + students[i].marks);
//		}
		
		for(Stud st : students)
		{
			System.out.println(st.name + " : " + st.marks);
		}
		
		
		
		
		
//		int nums[]=new int[6];
//		nums[0]=4;
//		nums[1]=8;
//		nums[2]=3;
//		nums[3]=9;
////		
////		for(int i=0;i<nums.length;i++)
////		{
////			System.out.println(nums[i]);
////		}
//		
//		// ** Enhanced for loop / for each **
//		for(int n : nums)
//		{
//			System.out.println(n);
//		}
	}
}
