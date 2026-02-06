import java.util.ArrayList;
import java.util.Random;

public class Arquero extends Personatge {
    private int daño = 2;
    private double precision = 20;

    public Arquero(String nombreHeroe) {
        super(nombreHeroe);

    }

    @Override
    public void atacar(Personatge objectiu) {
        Random rand = new Random();
        int enteroRandom = rand.nextInt(100);

        if (enteroRandom <= precision) {
            System.out.println("GOLPE CRITICO (x2 daño)");
            if (precision <= 100) {
                precision = precision + 20;
            } else {
                System.out.println("Precision al maximo");
            }
            int total = (daño * 2) * super.nivel;
            objectiu.dañoRecibido(total);
        } else {
            System.out.println("Fallaste la precision");
            int total = daño * super.nivel;
            objectiu.dañoRecibido(total);
        }
    }

    @Override
    public void opciones(ArrayList<Personatge> arena) {

    }

    public void asciiDibujo() {
        System.out.println("""
                  ░░                       \s
                ░░░░░░░░                   \s
                ░░░░░░░░░░                 \s
                ░░░░░░░░░░░░               \s
                ░░░░░░░░░░░░░░  ▒▒         \s
                ░░░░██░░░░██  ▒▒  ▒▒       \s
                  ░░░░░░░░░░▒▒      ▒▒     \s
                    ░░░░░░▒▒        ▒▒     \s
                  ▒▒▒▒▒▒▒▒▒▒▒▒      ▒▒  ▓▓ \s
                ░░▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓
                  ░░░░▒▒▒▒▒▒▒▒░░░░░░▒▒  ▓▓ \s
                    ▒▒▒▒▒▒▒▒        ▒▒     \s
                    ▒▒▒▒▒▒▒▒▒▒      ▒▒     \s
                    ▒▒▒▒▒▒▒▒  ▒▒  ▒▒       \s
                    ▓▓    ▓▓    ▒▒         \s
                    ▓▓    ▓▓               \s
                    ▓▓    ▓▓               \s
                  ▓▓▓▓    ▓▓▓▓             \s
                
                """);
    }



}
