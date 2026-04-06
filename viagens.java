import java.util.Scanner;
public class viagens {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a distancia que deseja percorrer em Km: ");
        int distancia = sc.nextInt();
        double cobrar;
        if (distancia <= 200) {
            cobrar = 0.50 * distancia;

        } else {
            cobrar = 0.45 * distancia;
        }
        System.out.printf("O preço da passagem é: R$ %.2f\n", cobrar);

    }
}