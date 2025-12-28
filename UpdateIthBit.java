import java.util.*;

public class UpdateIthBit{
    public static int ClearIthBit(int n , int i){
        int BitMask = 1<<i;
        return n^BitMask;

        //another way
        // int BitMask = ~(1<<i);
        // return n&BitMask;
    }

    public static int IthBit(int n , int i , int NewBit){
        n = ClearIthBit(n,i);
        int BitMask = NewBit<<i;
        return n|BitMask;

        //another way
        // if(NewBit == 0){
        //     return ClearIthBit(n,i); 
        // }
        // else{
        //     return SetIthBit(n,i);
        // }    
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        System.out.print("Enter I th Position : ");
        int i = s.nextInt();
        System.out.print("Enter New Bit : ");
        int NewBit = s.nextInt();
        System.out.print("Updated I th Bit is " + IthBit(n,i,NewBit));
    } 
}