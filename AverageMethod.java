import java.util.*;

public class AverageMethod{
    public static int Average(int x , int y , int z){
        return (x+y+z)/3;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter A : ");
        int a = s.nextInt();
        System.out.print("Enter B : ");
        int b = s.nextInt();
        System.out.print("Enter C : ");
        int c = s.nextInt();
        int result = Average(a,b,c);
        System.out.print("Average of A , B and C is " + result);
        s.close();
    }
}