import java.util.*;

public class CharacterPattern{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        char c='A';
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=i ; j++){
                System.out.print(c + " ");
                c++;
            }
            System.out.println();
        }
        s.close();
    }
}