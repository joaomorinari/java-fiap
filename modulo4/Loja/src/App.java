public class App {
    static void main(String[] args) {

        Produto caderno = new Produto();

        caderno.nome = "caderno";
        caderno.preco = 15.99;
        caderno .quantidade = 100;
        caderno .suficienteVenda = true;

        Produto caneta = new Produto();

        caneta.nome = "Caneta";
        caneta.preco = 5.99;
        caneta.quantidade = 150;
        caneta.suficienteVenda = true;

        System.out.println("nome do produto: " + caderno.nome);
        System.out.println("preço do produto: " + caderno.preco);
        System.out.println("quantidade do produto: " + caderno.quantidade);
        System.out.println("suficiente em estoque? " + caderno.suficienteVenda);

        System.out.println("nome do produto: " + caneta.nome);
        System.out.println("preço do produto: " + caneta.preco);
        System.out.println("quantidade do produto: " + caneta.quantidade);
        System.out.println("suficiente em estoque? " + caneta.suficienteVenda);


    }
}
