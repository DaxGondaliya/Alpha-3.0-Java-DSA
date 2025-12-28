import java.util.*;

public class pq7_3{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int pencil;
        int pen;
        int eraser;
        System.out.print("Enter the price of Pencil : ");
        pencil = s.nextInt();
        System.out.print("Enter the price of Pen : ");
        pen = s.nextInt();
        System.out.print("Enter the price of Eraser : ");
        eraser = s.nextInt();
        float total = (pencil + pen + eraser) ;
        System.out.println("Total bill is " + total);
        float gtotal = total + (total*0.18f);
        System.out.println("Total bill inluding 18% GST is " + gtotal);
    }
}