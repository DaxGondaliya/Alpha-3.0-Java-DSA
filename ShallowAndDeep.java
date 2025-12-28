public class ShallowAndDeep {
    public static void main(String arg[]){
        Student s1 = new Student();
        s1.name = "Daksh";
        s1.roll = 123;
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;
        
        //copy constructor called
        Student s2 = new Student(s1);
        //here changes for shallow copy are reflects but not for deep copy
        s1.marks[2] = 100;
        for(int i=0 ; i<s1.marks.length ; i++){
            System.out.println(s2.marks[i]);
        }

    }
}

class Student{
    String name;
    int roll;
    int marks[];

    Student(){
        marks = new int[3];
    }

    //deep copy constructor
    //this is deep copy here changes are not reflect in other object
    Student(Student s1){
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for(int i=0 ; i<marks.length ; i++){
            this.marks[i] = s1.marks[i];
        }
    }
    
    
    //shallow copy constructor
    //this is shallow copy here changes are reflect in other object
    // Student(Student s1){
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.marks = s1.marks;
    // }
}
