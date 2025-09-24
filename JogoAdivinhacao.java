import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1; 
        int tentativa;
        int tentativas = 0;

        System.out.println("=== Jogo da Adivinhação ===");
        System.out.println("Sera que voce consegue adivinha o número entre 1 e 100?");

        do {
            System.out.print("Digite seu palpite: ");
            tentativa = scanner.nextInt();
            tentativas++;

            if (tentativa < numeroSecreto) {
                System.out.println("O número secreto é MAIOR!");
            } else if (tentativa > numeroSecreto) {
                System.out.println("O número secreto é MENOR!");
            } else {
                System.out.println(" Parabéns! Você acertou!!! com " + tentativas + " tentativas!");
            }

        } while (tentativa != numeroSecreto);

        scanner.close();
    }
}

