import java.util.*;

public class DaxPattern{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n ; j++){
                if(i == 1 || i == n || j==1 || j ==n){
                    if((i == 1 && j == n) || (i == n && j == n)){
                        System.out.print("  ");
                    }
                    else{
                        System.out.print("* ");
                    }
                }
                else{
                        System.out.print("  ");
                }
            }
            System.out.println();
        }

            System.out.println();

        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n ; j++){
                if(i > n/2 + 1){
                    if((i >= n/2 + 2 && j == 1) || (i >= n/2 + 2 && j == n) || (i == n && j == 1) || (i == n && j == n)){
                        System.out.print("* ");
                    }
                    else{
                        System.out.print("  ");
                    }
                }
                if(i == n/2 + 1){
                    System.out.print("* ");
                }
                if(i < n/2 + 1){
                    if(j-i == n/2  || j+i == n/2 + 2){
                        System.out.print("* ");
                    }
                    else{
                        System.out.print("  ");
                    }
                }
            }
            System.out.println();
        }


            System.out.println();

        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n ; j++){
                if(i == j || i+j == n+1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}