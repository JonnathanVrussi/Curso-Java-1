import java.util.Scanner;


public class Condicionalesifelse {
   public static void main(String[] args) {
    // asignacion de variables 
    int dato=5;
    // Llamado a scanner 
    Scanner scanner = new Scanner(System.in);
   // Creacion de variables
    System.out.println("Dijite un nùmero");
    int numero= scanner.nextInt();
        // Condicional if (los dos iguales es == igualdad)
        if(numero==dato){
            System.out.println("El numero es igual a 5");
        }
        else {
            System.out.println("El numero es diferente de 5");
        }
   }
}
