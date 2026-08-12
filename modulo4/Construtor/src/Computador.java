public class Computador {

    String modelo;
    String marca;
    double preco;
    int memoriaRam;
    int espacoHd;
    String processador;
    boolean placaVideoDedicada;

    Fabricante fabricante;

    public Computador() {

    }

    public Computador(String marca, String modelo, double preco, int memoriaRam, int espacoHd, String processador, boolean placaVideoDedicada, Fabricante fabricante) {
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
        this.memoriaRam = memoriaRam;
        this.espacoHd = espacoHd;
        this.processador = processador;
        this.placaVideoDedicada = placaVideoDedicada;
        this.fabricante = fabricante;
    }
}