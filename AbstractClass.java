public class AbstractClass {
    public static void main(String arg[]){
        Horse h = new Horse();
        h.eat();
        h.walk();

        Chicken c = new Chicken();
        c.eat();
        c.walk();
    }
}

//cannot create object of abstract class
abstract class Animal{
    void eat(){
        System.out.println("Animal Eats");
    }

    //abstract method has no implementation like eat
    abstract void walk();
}

class Horse extends Animal{
    void walk(){
        System.out.println("Walks on 4 legs");
    }
}

class Chicken extends Animal{
    void walk(){
        System.out.println("Walks on 2 legs");
    }
}
