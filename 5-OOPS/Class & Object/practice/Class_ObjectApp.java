class Student {

    static int id;

    // Instance Initialization Block
    {
        id = 101;
        System.out.println("IIB Executed");
    }

    Student() {
        System.out.println("Constructor Executed");
    }
	
	static{
        System.out.println("static block Executed");
	}
		

    
}
public class Class_ObjectApp
{
	public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();
    }
}
	