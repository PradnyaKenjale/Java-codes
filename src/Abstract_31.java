
abstract class Car1
{
	
	// You cant create object of abstract class
	// the abstract method must be override in the child class
	// Abstract class can have both normal methods as well as abstract methods
	public abstract void drive();
	
	public void playMusic()
	{
		System.out.println("play music");
	}
}

class WagonR extends Car1 // concrete class
{
	public void drive()
	{
		System.out.println("Driving...");
	}
}
	
public class Abstract_31 {
	
	public static void main(String[] args)
	{
//		Car1 obj = new WagonR();
//		obj.drive();
//		
//		obj.playMusic();
		
		WagonR obj = new WagonR();
		obj.drive();
	}

}
