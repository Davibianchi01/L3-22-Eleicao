import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalVotantes, voto;
        int candidato1 = 0, candidato2 = 0, candidato3 = 0;

        System.out.print("Digite o número total de votantes: ");
        totalVotantes = scanner.nextInt();

        for (int i = 1; i <= totalVotantes; i++) {
            System.out.print("Votante " + i + ", digite seu voto (1, 2 ou 3): ");
            voto = scanner.nextInt();

            if (voto == 1) {
                candidato1++;
            } else if (voto == 2) {
                candidato2++;
            } else if (voto == 3) {
                candidato3++;
            } else {
                System.out.println("Voto inválido. Tente novamente.");
                i--; // repete o voto
            }
        }

        System.out.println("Votos do candidato 1: " + candidato1);
        System.out.println("Votos do candidato 2: " + candidato2);
        System.out.println("Votos do candidato 3: " + candidato3);
    }
}
