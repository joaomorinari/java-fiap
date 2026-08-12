import java.util.Scanner;

public class Main{
    static void main(String[] args) {

        Scanner user = new Scanner(System.in);

        System.out.println("Digite a quantidade de alunos");
        int qtd = user.nextInt();

        double somaNotas = 0;

        for (int i = 0; i < qtd; i++) {
            System.out.println("digite a nota do " + (i + 1) + "° Aluno");
            float nota = user.nextFloat();

            if ( nota < 0 || nota >10){
                System.out.println("nota invalida");
                i--;
            } else {
                somaNotas += nota;
            }
        }
double media = somaNotas / qtd;

        System.out.println("a media das notas da turma é: " + media);

    }
}