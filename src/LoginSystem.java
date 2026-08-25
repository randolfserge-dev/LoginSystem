import java.util.Scanner;
public class LoginSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();

        System.out.println("----------------------------------------");
        System.out.println("----------SEJA MUITO BEMVINDO!!---------");
        System.out.println("----------------------------------------");

        System.out.println("        ESCOLHA UMA OPÇÃO");
        System.out.println("        1 - CADASTRAR-SE");
        System.out.println("        2 - LOGIN ");
        int opt = scanner.nextInt();
        scanner.nextLine();

        boolean login = false;

        //FLUXO DE CADASTRO DO USUARIO//
        switch (opt) {
            case 1:

                System.out.print("Digite seu email: ");
                String email = scanner.nextLine();

                System.out.print("Crie um usuario: ");
                String usuario = scanner.nextLine();

                System.out.print("Crie uma senha: ");
                String senha = scanner.nextLine();

                boolean registered = userDAO.userRegister(email, usuario, senha);

                if (registered) {
                    System.out.println("CADASTRO FEITO COM SUCESSO!!");
                    break;

                } else {
                    System.out.println("FALHA AO REALIZAR O CADASTRO");
                }
                break;

            case 2: {

                System.out.println("           ----------------");
                System.out.println("           |FAÇA SEU LOGIN|");
                System.out.println("           ----------------");

                //FLUXO DE LOGIN DO USUARIO//

                int maxAttemps = 3;
                int attemps = 0;

                while (attemps < maxAttemps) {

                    System.out.print("Email ou usuario: ");
                    String user = scanner.nextLine();

                    System.out.print("Senha: ");
                    String password = scanner.nextLine();

                    String userLogin = userDAO.autenticarUsuario(user, password);

                    if (userLogin != null) {
                        System.out.println("SEJA MUITO BEMVINDO " + userLogin);
                        login = true;
                        break;

                    } else {
                        System.out.println("DADOS INCORRETOS!!");
                        attemps++;
                        if (attemps < maxAttemps) {
                            System.out.println("TENTE NOVAMENTE!!");
                        }
                    }
                }
            }
            if (!login) {
                System.out.println("SUA CONTA FOI SUSPENSA POR EXCESO DE TENTATIVAS :(");
            }
        }
    }
}