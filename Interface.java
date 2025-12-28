public class Interface {
    public static void main(String arg[]){
        // Queen q = new Queen();
        // q.moves();

        // Rook r = new Rook();
        // r.moves();

        // King  k = new King();
        // k.moves();

        Bear b = new Bear();
        b.herbivore();
        b.carnivore();
    }
}

interface Herbivore{
    void herbivore();
}

interface Carnivore{
    void carnivore();
}

class Bear implements Herbivore,Carnivore{
    public void herbivore(){
        System.out.println("Eat Grass");
    }

    public void carnivore(){
        System.out.println("Eat Meat");
    }
}

interface ChessPlyer{
    // here move is by default public and static bcs of Interface 
    void moves();
}

class Queen implements ChessPlyer{
    // here we need to make moves method public bcs of interface
    public void moves(){
        System.out.println("left , right , up , down , diagonal (all 4 diractions)");
    }
}

class Rook implements ChessPlyer{
    public void moves(){
        System.out.println("left , right , up , down");
    }
}

class King implements ChessPlyer{
    public void moves(){
        System.out.println("left , right , up , down , diagonal(1 step all direction)");
    }
}
