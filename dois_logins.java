import java.util.Scanner;
public class dois_logins {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o usuário: ");
        String usuario = sc.next();
        System.out.print("Digite a senha: ");
        String senha = sc.next();
        if ((usuario.equals("atila") && senha.equals("12345")) ||

                (usuario.equals("olivi") && senha.equals("54321"))) {
            System.out.println("Seja bem vindo!");
        } else {
            System.out.println("Usuário e senha não conferem");
        }

    }
}