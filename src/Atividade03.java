public class Atividade03 {
    public static void main(String[] args) {
        int[] numero = {5, 10};
        int numero1 = numero[0];

        numero[0] = numero[1];
        numero[1] = numero1;

        System.out.println(numero[1]);

    }
}
