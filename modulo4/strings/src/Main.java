public class Main{
    static void main(String[] args) {

        String nomeEmpresa = "Morinari";
        String nomeEmpresa2 = new String("Morinari");

        {
            boolean isEqual = (nomeEmpresa.equals(nomeEmpresa2));
            System.out.println(isEqual);
        }

    }
}