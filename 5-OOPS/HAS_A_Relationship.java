class Engine
{
	void start(){
		System.out.println("Engine started");
	}
}
class Car
{
	Engine engine = new Engine();
	void run()
	{
		engine.start();
		System.out.println("Car is Running");
	}
}
public class HAS_A_Relationship
{
	public static void main(String x[])
	{
		Car c = new Car();
		
		c.run();
	}
}