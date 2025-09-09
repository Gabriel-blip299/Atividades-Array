import java.util.Scanner;

public class Atividade04 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int num = scan.nextInt();

        System.out.println("Digite outro numero: ");
        int num2 = scan.nextInt();

        System.out.println("Digite outro numero: ");
        int num3 = scan.nextInt();

        double media = (num + num2 + num3) / 3;

        int[] array = {num, num2, num3};

        System.out.println("Seus numeros são: ");
        System.out.println(array[0]);
        System.out.println(array[1]);
        System.out.println(array[2]);
        System.out.println("E sua média é: " +  media);
    }
}
