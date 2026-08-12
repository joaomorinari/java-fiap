public class App {

        public static void main(String[] args) {

            Computador pc = new Computador();
            pc.modelo = "G5";
            pc.marca = "Dell";
            pc.espacoHd = 256;
            pc.memoriaRam = 8;
            pc.placaVideoDedicada = true;
            pc.processador = "i7";
            pc.preco = 5200.50;

            Fabricante dell = new Fabricante();

            dell.nome = "Dell";
            dell.endereco = "Novo Hamburgo, Brasil";

            pc.fabricante = dell;

            Computador note = new Computador();
            note.modelo = "Macbook Pro";
            note.marca = "Apple";
            note.placaVideoDedicada = false;
            note.espacoHd = 512;
            note.memoriaRam = 16;
            note.processador = "i5";
            note.preco = 15000.00;

            Fabricante apple = new Fabricante();


            apple.nome = "Apple";
            apple.endereco = "Novo Hamburgo, Brasil";

            note.fabricante = apple;

        }

    }


