class Student
{
	private int id;
	private String name;
	public Student(){}
	public Student(int id,String name)
	{
		this.id = id;
		this.name = name;
	}
	
	public String toString()
	{
		return "ID : "+this.id+"\nNAME : "+this.name;
	}
}
public class MyPracticeApp
{	
	public static void main(String x[])
	{	
		Student student = new Student(101,"Tahir Mulani");
		System.out.println(student);
	}
}