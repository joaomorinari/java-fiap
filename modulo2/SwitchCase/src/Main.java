import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner usuario = new Scanner(System.in);

        System.out.println("Escolha uma opção \n"
                + "1- pesquisar funcionario \n"
                + "2- cadastrar funcionario \n"
                + "3- listar funcionarios \n"
                + "4- sair");

        int opcao = usuario.nextInt();

        switch (opcao){
            case 1:
                System.out.println(opcao + " - pesquisar funcionario");
                break;
            case 2:
                System.out.println(opcao + " - cadastrar funcionario");
                break;
            case 3:
                System.out.println(opcao + " - listar funcionarios");
                break;
            case 4:
                System.out.println(opcao + " - sair");

            default:
                System.out.println("opcao invalida");
        }

    }
}