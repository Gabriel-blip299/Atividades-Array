import java.util.Scanner;

public class Atividade08 {
    public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);

            int[] aa = new int[8];
            int[] bb = new int[8];

            for (int i = 0; i < aa.length; i++) {
                System.out.print("Digite o " + (i+1) + "º número: ");
                aa[i] = scan.nextInt();
            }

            for (int i = 0; i < bb.length; i++) {
                bb[i] = aa[i] * 3;
            }

            // Mostrando os valores de B
            System.out.println("\nVetor B (elementos de A multiplicados por 3):");
            for (int i = 0; i < bb.length; i++) {
                System.out.println("bb = " + bb[i]);
            }
    }
}
