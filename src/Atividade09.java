import java.util.Scanner;

public class Atividade09 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String[] modelos = new String[5];
        double[] consumo = new double[5];

        for (int i = 0; i < modelos.length; i++) {
            System.out.print("Digite o modelo do " + (i + 1) + "º carro: ");
            modelos[i] = scan.nextLine();

            System.out.print("Digite o consumo (km/l) do " + modelos[i] + ": ");
            consumo[i] = scan.nextDouble();
            scan.nextLine();
        }


        double maiorConsumo = consumo[0];
        int economico = 0;

        for (int i = 1; i < consumo.length; i++) {
            if (consumo[i] > maiorConsumo) {
                maiorConsumo = consumo[i];
                economico = i;
            }
        }

        System.out.println("Carro econômico: " + modelos[economico] +
                " com consumo de " + maiorConsumo);

        System.out.println("Litros necessários para percorrer 1000 km:");
        for (int i = 0; i < modelos.length; i++) {
            double litros = 1000 / consumo[i];
            System.out.println(modelos[i] + ": " + litros + " litros");
        }
    }
}
