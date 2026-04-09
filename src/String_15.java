
public class String_15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// String is a class in java
		String name1 = "Navin";
		name1 = name1 + "Redddy";
		System.out.println(name1);
		String name = new String("navin");
		
		System.out.println(name);
		System.out.println(name.hashCode());
		
		System.out.println("Hello " + name);
		System.out.println(name.charAt(1));
		System.out.println(name.concat(" reddy"));
		
		// ********* StrnigBuffer ********* 
		
		StringBuffer sb = new StringBuffer("Navin");
		System.out.println(sb.capacity());		// Gives capacity is 16 byte / characters
		System.out.println(sb.length());
		
		sb.append(" Reddy");
		sb.deleteCharAt(2);
		sb.insert(0, "Java ");
		sb.setLength(30);
		sb.ensureCapacity(100);
		System.out.println(sb);
		
		String str = sb.toString();
	}

}
