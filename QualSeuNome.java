import java.util.Scanner;

public class QualSeuNome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Qual é o seu nome? ");
        String nome = scanner.nextLine();

        System.out.print("Quantos anos você tem? ");
        int idade = scanner.nextInt();
        
        int idadeFutura = idade + 5;

        System.out.println(
            "Olá, " + nome + "! Daqui a 5 anos você terá " + idadeFutura + " anos."
        );

        scanner.close();
    }
}
