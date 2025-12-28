public class Super {
    public static void main(String arg[]){
        Horse h = new Horse();
        System.out.println(h.color);
    }
}

class Animal{
    String color;
    Animal(){
        System.out.println("Animal class Constructor called.");
    }
}

class Horse extends Animal{
    Horse(){
        super.color = "brown";
        // if we do not create super keyword compiler automatically create and first called parent constructor besore child class 
        // super();
        // here when obj is created Horse constructor called it called Parent class constructor throught super keyword .
        System.out.println("Horse class Constructor called.");
    }
}
