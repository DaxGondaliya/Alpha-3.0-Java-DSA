public class Static {
    public static void main(String arg[]){
        Student s1 = new Student();
        s1.SchoolName = "ABC";

        Student s2 = new Student();
        System.out.println(s2.SchoolName);
        
        Student s3 = new Student();
        // if we changes in static properties it reflects on all obj of those class
        s3.SchoolName = "XYZ";
        
        System.out.println(s2.SchoolName);

    }
}

class Student {
    String name;
    int roll;

    static String SchoolName;

}