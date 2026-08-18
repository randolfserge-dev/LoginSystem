import java.util.Scanner;
public class LoginSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("----------------------------------------");
        System.out.println("----------SEJA MUITO BEMVINDO!!---------");
        System.out.println("----------------------------------------");

        System.out.println("        -----------------------");
        System.out.println("        |C A D A S T R E - S E|");
        System.out.println("        -----------------------");

        //FLUXO DE CADASTRO DO USUARIO//

        String[] emailsSignIn = new String[1];
        String[] userSignIn = new String[1];
        String[] passwordSignIn = new String[1];

        System.out.print("Digite seu email: ");
        emailsSignIn[0] = scanner.nextLine();

        System.out.print("Crie um usuario: ");
        userSignIn[0] = scanner.nextLine();

        System.out.print("Crie uma senha: ");
        passwordSignIn[0] = scanner.nextLine();

        System.out.println("CADASTRO FEITO COM SUCESSO!!");

        System.out.println("           ----------------");
        System.out.println("           |FAÇA SEU LOGIN|");
        System.out.println("           ----------------");

        //FLUXO DE LOGIN DO USUARIO//

        int maxAttemps = 3;
        int attemps = 0;
        boolean login = false;

        while (attemps < maxAttemps) {

            System.out.print("Email ou usuario: ");
            String user = scanner.nextLine();

            System.out.print("Senha: ");
            String password = scanner.nextLine();

            if (user.equals(userSignIn[0]) || user.equals(emailsSignIn[0]) && password.equals(passwordSignIn[0])) {
                System.out.println("SEJA MUITO BEMVINDO " + userSignIn[0]);
                login = true;
                break;

            } else {
                System.out.println("DADOS INCORRETOS!!");
                attemps++;
                if (attemps < maxAttemps){
                    System.out.println("TENTE NOVAMENTE!!");
                }
            }
        }
        if (!login){
            System.out.println("SUA CONTA FOI SUSPENSA POR EXCESO DE TENTATIVAS :(");
        }
    }
}
