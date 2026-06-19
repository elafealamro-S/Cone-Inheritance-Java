
import java.util.Scanner;


public class TestCone {

    
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       System.out.println("***Cone***");
       System.out.println("--------------");
       System.out.print("Please, enter the Cone's base radius:");
       double radius=in.nextDouble();
       System.out.print("Please, enter the Cone's base height:");
       double height=in.nextDouble();
       System.out.println("--------------");
       System.out.println("Cone information :");
       
       
       Cone c= new Cone(radius,height);
       System.out.println(c.toString());
       
               
    }
    
}
