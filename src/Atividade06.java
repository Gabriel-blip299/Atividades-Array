import java.util.Scanner;

public class Atividade06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++){
            System.out.println("Digite o numero: " + (i + 1) + "º numero");
            numeros[i] = sc.nextInt();
        }

        for (int i = 0; i < numeros.length; i++){
            if(numeros[i] % 2 == 0){
                System.out.println(numeros[i]);
            }
        }
    }
}
