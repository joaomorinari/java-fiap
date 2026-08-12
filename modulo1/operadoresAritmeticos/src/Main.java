/*
public class Main{
    public static void main(String[] args){
        System.out.println("5/2= " + 5/2);
    }
}*/ //o programa exibe como resultado 2 pois nao está como float e vai resultar somente numeros inteiros

/*
public class Main {
    public static void main(String[] args) {
        System.out.println("5/2= " + 5f / 2f);
    }
}
*/

//tipando corretamente exibe o resultado correto

public class Main{
    public static void main(String[] args) {
       byte quantidadeDeUvasVerdes = 50;
       byte quantidadeDeUvasRoxas = 120;

       int totalDeUvas = quantidadeDeUvasRoxas + quantidadeDeUvasVerdes;

       System.out.println(totalDeUvas);
    }
}