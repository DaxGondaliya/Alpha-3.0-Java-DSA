import java.util.*;

public class ShortestPath{
    public static float path(String Direction){
        int x=0,y=0;
        float shortestpath;
        for(int i=0 ; i<Direction.length() ; i++){
            char dir = Direction.charAt(i); 
            if(dir == 'w' || dir == 'W'){
                x--;
            }
            else if(dir == 'e' || dir == 'E'){
                x++;
            }
            else if(dir == 'n' || dir == 'N'){
                y++;
            }
            else{ //for dir == 's' || dir == 'S'
                y--;
            }
        }
        shortestpath = (float)Math.sqrt(Math.pow(y,2)+Math.pow(x,2));
        return shortestpath;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Direction : ");
        String Direction = s.next();
        System.out.print("Shortest Path = " + path(Direction));
        s.close();
    }
}