import java.util.*;

public class pq21_1 {
    public static void main(String arg[]){
        Complex c1 = new Complex();
        c1.SetData();
        Complex c2 = new Complex();
        c2.SetData();

        Complex c3 = new Complex();
        c3.Sum(c1, c2);
        c3.Difference(c1, c2);
    }
}

class Complex{
    int real , img;
    Scanner s = new Scanner(System.in);

    void SetData(){
        System.out.print("Enter Real & Imaginory part of Complex Number : ");
        real = s.nextInt();
        img= s.nextInt();
    }

    void Sum(Complex o1 , Complex o2){
        System.out.println("Sum = " + (o1.real+o2.real) + " + " + (o1.img+o2.img)+"i");
    }
    
    void Difference(Complex o1 , Complex o2){
    }
    
    // void Product(Complex o1 , Complex o2){
    //     Complex ans;
    //     ans.real = o1.real*o2.real - o1.img*o2.img;
        ans.img = o1.real*o2.img + o1.img*o2.real;
    // }
}
