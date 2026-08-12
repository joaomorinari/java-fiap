public class App {

    static void main(String[] args) {


        ContaBancaria cb = new ContaBancaria();

        cb.nomeTitular = "Joao";
        cb.numeroConta = 10;
        cb.saldo = 768.5f;
        cb.contaAtiva = true;

        System.out.println("nome: " + cb.nomeTitular);
        System.out.println("n conta: " + cb.numeroConta);
        System.out.println("saldo: " + cb.saldo);
        System.out.println("conta ativa: " + cb.contaAtiva);

    }
}