public class Computador {

    //Atributos
    String modelo;
    String marca;
    double preco;
    int memoriaRam;
    int espacoHd;
    String processador;
    boolean placaVideoDedicada;
    Fabricante fabricante;

    //Métodos
    double calcularDesconto(double desconto) {
        return preco * desconto;
    }

    //Valida se é possível adicionar a memória e ajusta o preço do computador
    boolean adicionarMemoriaRam(int quantidade) {

        //Valida se é possível adicionar essa quantidade de memória (múltiplos de 2)
        if (quantidade % 2 == 1) {
            return false;
        }

        memoriaRam += quantidade; //memoriaRam = memoriaRam + quantidade
        preco += quantidade * 150; //Cada 1GB de memória custa 150 reais

        return true;
    }

}