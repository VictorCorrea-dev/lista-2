import java.util.Scanner;
public class desc_combustiveis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a quantidade de litros: ");
        double litros = sc.nextDouble();
        System.out.print("Digite o tipo de combustível (A para Álcool, G para Gasolina): ");
        String tipo = sc.next();
        double preco = 0;
        double desconto = 0;
        if (tipo.equalsIgnoreCase("A")) {
            preco = 2.89;
            if (litros <= 20) {
                desconto = 0.03;
            } else {
                desconto = 0.05;
            }
        } else if (tipo.equalsIgnoreCase("G")) {
            preco = 4.95;
            if (litros <= 20) {
                desconto = 0.04;
            } else {
                desconto = 0.06;
            }

        } else {
            System.out.println("Tipo de combustível inválido!");
            return;
        }
        double valor = litros * preco;
        double valorFinal = valor - (valor * desconto);
        System.out.printf("Valor a pagar: R$ %.2f\n", valorFinal);
    }
}