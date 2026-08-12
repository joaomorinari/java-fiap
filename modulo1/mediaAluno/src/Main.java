import java.util.Scanner;

public class Main{
      //esses exercicios equivalem as aulas de entrada de dados.
    /**notas do aluno:
     * 7 na prova semestral
     * 5 no trabalho de conclusao
     * 10 e 6 como media nas avaliações intermediárias
     * professor atribui +1 ponto na media
     */


        public static void main(String[] args){

            Scanner entrada = new Scanner(System.in);
            System.out.println("Digite a nota da prova semestral");
            float ps = entrada.nextFloat();

            System.out.println("Digite a nota do tcc");
            float tcc = entrada.nextFloat();

            System.out.println("Digite a nota da avaliacao 1");
            float av1 = entrada.nextFloat();

            System.out.println("Digite a nota da avaliacao 2");
            float av2 = entrada.nextFloat();

            double mediaFinal = ps * 0.5 + tcc * 0.3 + ((av1 + av2) / 2) * 0.2;

            mediaFinal++;

            System.out.println(mediaFinal);

            if (mediaFinal >=6)
                System.out.println("Aprovado!");
                else if (mediaFinal >=3)
                System.out.println("Recuperação");
            else
                    System.out.println("Reprovado");

    }
}