import java.util.*;

public class product {
    public static void main(String arg[]) {
        int a = 0, b = 0;
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Value of a : ");
        a = s.nextInt();
        System.out.print("Enter Value of b : ");
        b = s.nextInt();

        int mul = a * b;
        System.out.print("The sum of a and b is ");
        System.out.print(mul);
    }
}