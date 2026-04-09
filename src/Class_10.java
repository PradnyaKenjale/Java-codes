class Computer
{
	public void playMusic() 
	{
		System.out.println("Music Playing...");
	}
	
	public String getMeAPen(int cost)
	{
		if(cost>=10)
			return "Pen";
		
		return "Nothing";
	}
}
public class Class_10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Computer obj = new Computer();
		obj.playMusic();
		
		String str;
		str= obj.getMeAPen(10);
		System.out.println(str);
	}

}
