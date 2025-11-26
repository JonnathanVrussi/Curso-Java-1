import java.util.Scanner;

public class Entrada {
    
    public static void main(String[] args) {

        // Llamado a scanner 
        Scanner scanner = new Scanner(System.in);
        // Primera salida que le muestra al usuario para que escriba el nombre 
        System.out.println("Cual es tu nombre");
        String nombre = scanner.nextLine();
        System.out.println("Cuantos años tienes ?");
        int edad= scanner.nextInt();
        // cierre metodo nextline()
        scanner.nextLine();
        System.out.println("Cual es tu comida favorita ?");
        String comida = scanner.nextLine();

        // Espacio para mostrar la salida 
        System.out.println("Hola"+nombre);
        System.out.println("Tienes"+edad+"años");
        System.out.println("Tu comida favorita es :"+comida);
    }
}

