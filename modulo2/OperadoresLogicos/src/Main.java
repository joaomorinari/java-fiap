/*

 * exercicio para fixar IF ELSE

 * Uma academia permite a entrada apenas de alunos
com matrícula ativa e idade mínima de 16 anos.
Escreva um programa que informe se a entrada
deve ser liberada ou negada.
 */

public class Main{

    static void main(String[] args) {

        boolean matricula = true;
        int idade = 16;
        if (matricula && idade >=16){
            System.out.println("Entrada liberada");
        } else{
            System.out.println("Entrada Negada");
        }
    }
}