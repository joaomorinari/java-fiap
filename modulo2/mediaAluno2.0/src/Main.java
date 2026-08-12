public class Main{
        /**notas do aluno:
         * 7 na prova semestral
         * 5 no trabalho de conclusao
         * 10 e 6 como media nas avaliações intermediárias
         * professor atribui +1 ponto na media
         */
        public static void main(String[] args){
            int ps = 7, tcc = 5, av1 = 10, av2 = 6;

            double mediaFinal = ps * 0.5 + tcc * 0.3 + ((av1 + av2) / 2) * 0.2;

            mediaFinal++;

            System.out.println(mediaFinal);

            if (mediaFinal >=6){
                System.out.println("Aprovado!")
            }
    }
}