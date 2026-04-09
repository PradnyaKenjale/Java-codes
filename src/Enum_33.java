
enum Status
{
	Running, Failed, Pending, Success; // instead of using numbers and strings we use named constants
}
public class Enum_33 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Status s = Status.Success;
//		System.out.println(s);
//		System.out.println(s.ordinal());
		
		Status[] ss = Status.values();
		
		for(Status s : ss)
		{
			System.out.println(s + " : " + s.ordinal());
		}

	}

}
