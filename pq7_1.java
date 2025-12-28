import java.util.*;

public class pq7_1{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter First number : ");
        int a = s.nextInt();
        System.out.print("Enter Second number : ");
        int b = s.nextInt();
        System.out.print("Enter Third number : ");
        int c = s.nextInt();
        float avg = (a+b+c)/3;
        System.out.print("The Avarage of a , b and c is " + avg);
    }
}