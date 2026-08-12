import java.time.LocalDate;
import java.time.Period;

public class Main {
    static void main(String[] args) {

        LocalDate nascimento = LocalDate.of(2008, 6, 26);
        LocalDate hoje = LocalDate.now();

        System.out.println("Igual: " + nascimento.isEqual(hoje));
        System.out.println("Antes: " + nascimento.isBefore(hoje));
        System.out.println("Depois: " + nascimento.isAfter(hoje));

        Period periodo = Period.between(nascimento, hoje);
        System.out.println(periodo.getYears() + "Anos");
        System.out.println(periodo.getMonths() + "Meses");
        System.out.println(periodo.getDays() + "Dias");
        



    }
}