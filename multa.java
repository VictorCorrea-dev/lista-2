import java.util.Scanner;

public class multa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a velocidade em Km/h: ");
        int velocidade = sc.nextInt();
        int limite = 80;
        if (velocidade > limite) {
            int excesso = velocidade - limite;
            int multa = excesso * 50;
            System.out.println("Limite = " + limite + "Km/h");
            System.out.println("Excedeu " + excesso + "Km/h");
            System.out.println("Valor da multa: R$ " + multa);
        } else {
            System.out.println("Dentro do limite. Sem multa.");
        }
    }

}