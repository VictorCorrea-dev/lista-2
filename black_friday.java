import java.util.Scanner;
public class black_friday {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor total da compra: R$ ");
        double valor = sc.nextDouble();
        System.out.println("\nForma de pagamento:");
        System.out.println("1 - À vista (10% de desconto)");
        System.out.println("2 - Cartão de débito (5% de desconto)");
        System.out.println("3 - Cartão de crédito (3% de desconto)");
        System.out.println("4 - PIX (7.5% de desconto)");
        System.out.print("Escolha a opção: ");
        int opcao = sc.nextInt();
        double desconto = 0;
        if (opcao == 1) {
            desconto = 0.10;
        } else if (opcao == 2) {
            desconto = 0.05;
        } else if (opcao == 3) {
            desconto = 0.03;
        } else if (opcao == 4) {
            desconto = 0.075;
        } else {
            System.out.println("Opção inválida!");
            return;

        }
        double valorFinal = valor - (valor * desconto);
        System.out.printf("Valor final a pagar: R$ %.2f\n", valorFinal);
    }
}