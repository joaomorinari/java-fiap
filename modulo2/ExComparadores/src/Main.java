public class Main {
    static void main(String[] args) {
       /* Um parque aquático permite a entrada somente para pessoas com 12 anos ou mais.
Além disso, a pessoa precisa possuir ingresso válido.
 Informe se a entrada foi autorizada ou negada.*/

        int idade = 11;
        boolean ingresso = true;


        boolean entrada = idade >= 12 && ingresso;
        System.out.println("Entrada Liberada");

    }
}