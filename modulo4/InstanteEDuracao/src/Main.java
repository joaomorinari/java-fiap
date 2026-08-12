import java.time.Duration;
import java.time.Instant;

public class Main{
    static void main(String[] args) throws Exception{
        Instant inicio = Instant.now();
        Thread.sleep(6000);

        Instant fim = Instant.now();

        Duration duracao = Duration.between(inicio, fim);

        System.out.println("Duraçao em nanossegundos" + duracao.toNanos());
        System.out.println("Duraçao em milisegundos" + duracao.toMillis());
        System.out.println("Duraçao em minutos" + duracao.toMinutes());
        System.out.println("Duraçao em horas" + duracao.toHours());

    }
        }