public class Main{
    public static void main(String[] args){

        //E -> &&

        var media = 7;
        var presenca = 90;
        boolean passouAno = media <= 6 && presenca > 75;
        System.out.println(passouAno);

        //OU -> ||
        var idade = 18
        boolean gratuito = idade < 5 || idade > 65;
        System.out.println(gratuito);


        // Negação -> Invertendo o resultado booleano

        var
        boolean podeDirigir = !(idade < 18);
        System.out.println(podeDirigir);
    }
}