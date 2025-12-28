public class CopyConstructor{
    public static void main(String arg[]){
        Student s1 = new Student();
        s1.name = "Daksh";
        s1.roll = 123;
        s1.password = "abc";

        Student s2 = new Student(s1);
        s2.password = "xyz";
        
    }
}

class Student{
    String name;
    int roll;
    String password;

    // for create other constructor we need to create default constructor own
    Student(){}

    Student(Student s1){
        this.name = s1.name;
        this.roll = s1.roll;
    }
}