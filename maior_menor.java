import java.util.Scanner;
public class maior_menor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int n1 = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int n2 = sc.nextInt();
        System.out.print("Digite o terceiro número: ");
        int n3 = sc.nextInt();
// soma
        int soma = n1 + n2 + n3;

// média
        int media = soma / 3;
// maior
        int maior = n1;
        if (n2 > maior) {
            maior = n2;
        }
        if (n3 > maior) {
            maior = n3;
        }
// menor
        int menor = n1;
        if (n2 < menor) {
            menor = n2;
        }
        if (n3 < menor) {
            menor = n3;
        }
        System.out.println("\n**********");
        System.out.println("maior = " + maior);
        System.out.println("menor = " + menor);
        System.out.println("soma = " + soma);
        System.out.println("media = " + media);
    }
}