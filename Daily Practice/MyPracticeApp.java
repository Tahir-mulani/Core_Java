import java.util.Objects;
class Student
{
	private int id;
	private String name;
	public Student(int id,String name)
	{
		this.id = id;
		this.name = name;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		if(this == obj)
		{
			return true;
		}  
		
		if (!(obj instanceof Student other))
            return false;
		
		return id == other.id;
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(id);
	}
}
public class MyPracticeApp
{	
	public static void main(String x[])
	{	
		Student s1 = new Student(101, "Tahir");
		Student s2 = new Student(104, "Tahir");
		System.out.println(s1.equals(s2));
	}
}