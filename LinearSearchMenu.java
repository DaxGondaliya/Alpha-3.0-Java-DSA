public class LinearSearchMenu{

    public static int linearsearch(String menu[] , String key){
        for(int i=0 ; i<menu.length ; i++){
            if(menu[i] == key){
                return i;
            }
        }
        return -1;
     }
    
    public static void main(String arg[]){
        String menu[] = {"dosa" , "samosa" , "pepsi" , "coke" , "chole bhature" , "frooti"};
        String key = "coke";

        int index = linearsearch(menu , key);
        if(index == -1){
            System.out.print("NOT FOUND");
        }
        else{
            System.out.print("Dish is at Index : " + index);
        }
    }
}