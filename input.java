import java.util.*;

public class input {
    public static void main(String arg[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Name : ");
        String name = sc.nextLine();
        System.out.print("Hello ");
        System.out.println(name);

    }

    // for read full line with space use nextLine() func.
    // System.out.print("Enter Your Name : ");
    // String fname = sc.nextLine();
    // System.out.print("Hello ");
    // System.out.println(fname);

    // for read integer use nextInt() func.
    // int num = sc.nextInt();
    // System.out.print(num);
}
