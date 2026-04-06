import java.util.Scanner;
public class grandezas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual grandeza deseja calcular? ");
        System.out.println("1. Tensão (em Volt)");
        System.out.println("2. Resistência (em Ohm)");
        System.out.println("3. Corrente (em Ampére)");
        System.out.println("4. Sair do programa");
        int opcao = sc.nextInt();
        if (opcao == 1) {
            System.out.print("Digite a Resistência (R): ");
            double R = sc.nextDouble();
            System.out.print("Digite a Corrente (I): ");
            double I = sc.nextDouble();
            double U = R * I;
            System.out.println("Tensão (U) = " + U + " V");
        } else if (opcao == 2) {
            System.out.print("Digite a Tensão (U): ");
            double U = sc.nextDouble();
            System.out.print("Digite a Corrente (I): ");
            double I = sc.nextDouble();

            double R = U / I;
            System.out.println("Resistência (R) = " + R + " Ohm");
        } else if (opcao == 3) {
            System.out.print("Digite a Tensão (U): ");
            double U = sc.nextDouble();
            System.out.print("Digite a Resistência (R): ");
            double R = sc.nextDouble();
            double I = U / R;
            System.out.println("Corrente (I) = " + I + " A");
        } else if (opcao == 4) {
            System.out.println("Encerrando o programa...");
        } else {
            System.out.println("Opção inválida!");
        }
    }
}