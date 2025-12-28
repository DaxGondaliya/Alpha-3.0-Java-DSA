import java.util.*;

public class CircleArea {
    public static void main(String arg[]){
        float r;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Radius of The Circle : ");
        r = s.nextFloat();
        float area = 3.14f * r * r ; 
        System.out.print("The Area of The Circle is ");
        System.out.print(area);
        s.close();
    }
}
