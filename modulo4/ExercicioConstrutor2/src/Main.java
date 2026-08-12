public class Main {
    public static void main(String[] args) {

        Celular celular1 = new Celular();

        celular1.marca = "Samsung";
        celular1.modelo = "Galaxy S24";
        celular1.preco = 4500;
        celular1.armazenamento = 256;
        celular1.tem5G = true;

        Celular celular2 = new Celular();

        celular2.marca = "Apple";
        celular2.modelo = "iPhone 16";
        celular2.preco = 7200;
        celular2.armazenamento = 128;
        celular2.tem5G = true;

        System.out.println("=== CELULAR 1 ===");
        System.out.println("Marca: " + celular1.marca);
        System.out.println("Modelo: " + celular1.modelo);
        System.out.println("Preço: " + celular1.preco);
        System.out.println("Armazenamento: " + celular1.armazenamento + " GB");
        System.out.println("5G: " + celular1.tem5G);

        System.out.println();

        System.out.println("=== CELULAR 2 ===");
        System.out.println("Marca: " + celular2.marca);
        System.out.println("Modelo: " + celular2.modelo);
        System.out.println("Preço: " + celular2.preco);
        System.out.println("Armazenamento: " + celular2.armazenamento + " GB");
        System.out.println("5G: " + celular2.tem5G);
    }
}