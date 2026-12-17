class Student implements Cloneable {
    int id = 101;
    String name = "Tahir";

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

class MainApp {
    public static void main(String[] args) throws Exception {

        Student s1 = new Student();

        Student s2 = (Student) s1.clone();

        System.out.println(s1.name);
        System.out.println(s2.name);
    }
}