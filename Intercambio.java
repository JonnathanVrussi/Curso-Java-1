public class Intercambio {

    public static void main(String[] args) {
        
        String x = "Agua" ;

       String  y = "Coca cola";

       String temp;

        temp=x;
        x= y; 
        y= temp; 

       System.out.println("X: " + x);
       System.out.println("Y: " + y);
    }
}


