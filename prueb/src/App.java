import java.util.Random;

public class NumeroParImpar {
    public static void main(String[] args) {
        Random random = new Random();
        
        int numero = random.nextInt(10) + 1; // número entre 1 y 10
        
        System.out.println("El número generado es: " + numero);
        
        if (numero % 2 == 0) {
            System.out.println("Es par");
        } else {
            System.out.println("Es impar");
        }
    }
}
