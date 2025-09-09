import java.util.Scanner;

public class Atividade05 {
    public static void main(String[] args) {
        Scanner  scan = new Scanner(System.in);

        System.out.println("Digite um nome: ");
        String nome = scan.nextLine();

        System.out.println("Digite um nome: ");
        String nome2 = scan.nextLine();

        System.out.println("Digite um nome: ");
        String nome3 = scan.nextLine();

        String[] array = {nome, nome2, nome3};

        System.out.println("Seu nome é: " + nome);
        System.out.println("Seu nome dois é : " + nome2);
        System.out.println("Seu nome três é : " + nome3);
    }
}
