import java.util.*;

public class Calculator{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter A : ");
        int a = s.nextInt();
        System.out.print("Enter Choice (+ , - , * , / , %) : ");
        char choice = s.next().charAt(0);
        System.out.print("Enter B : ");
        int b = s.nextInt();
        switch(choice){
            case '+' : System.out.print(a + " + " + b + " = " + (a+b));
                    break;
            case '-' : System.out.print(a + " - " + b + " = " + (a-b));
                    break;
            case '*' : System.out.print(a + " * " + b + " = " + (a*b));
                    break;
            case '/' : System.out.print(a + " / " + b + " = " + (a/b));
                    break;
            case '%' : System.out.print(a + " % " + b + " = " + (a%b));
                    break;
            default : System.out.print("Enter Valid Choice.");
                    break;
        }
        s.close();
    }
}