public class OOPS{
    public static void main(String arg[]){
    Pen p1 = new Pen();

    p1.setColor("Blue");
    System.out.println(p1.getColor());
    p1.setTip(5);
    System.out.println(p1.getTip());
    p1.setColor("Yellow");
    System.out.println(p1.getColor());
    }
}

class Pen{
    private String color;
    private int tip;

    String getColor(){
        return this.color;
    }

    int getTip(){
        return this.tip;
    }

    void setColor(String NewColor){
        color = NewColor;
    }

    void setTip(int NewTip){
        tip = NewTip;
    }
}