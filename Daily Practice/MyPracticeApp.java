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
	public void setId(int id)
	{
		this.id = id;
	}
	public int getId()
	{
		return id;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public String getName()
	{
		return name;
	}
}
public class MyPracticeApp
{	
	public static void main(String x[])
	{	
		Student student = new Student(101,"Tahir Mulani");
		System.out.println("ID: "+student.getId());
		System.out.println("NAME: "+student.getName());
	}
}