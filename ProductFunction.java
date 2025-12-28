import java.util.*;

public class ProductFunction{

    public static int Product(int x , int y){
        int product = x * y;
        return product;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int a , b , res ;
        System.out.print("Enter First Number : ");
        a = s.nextInt();
        System.out.print("Enter Second Number : ");
        b = s.nextInt();
        res = Product(a , b);
        System.out.print(a + " X " + b + " = " + res);
    }
}