import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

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

        asciiDibujo();

        menuArquero();

        Scanner sc = new Scanner(System.in);

        System.out.print("\n--> ");

        int respuesta = sc.nextInt();

        switch (respuesta) {
            case 1:
                System.out.println("A quien quieres atacar? 0-" + arena.size());
                for (int i = 0; i < arena.size(); i++) {
                    System.out.println(i + ". " + arena.get(i).nombreHeroe);
                }
                int varAtaque = sc.nextInt();

                atacar(arena.get(varAtaque));

                super.xp++;

                subidaNivel(xp);

                if (arena.get(varAtaque).puntosVida <= 0) {
                    arena.remove(varAtaque);
                }
                sc.nextLine();
                sc.nextLine();
                break;
            case 2:
                System.out.println("Curandote...");
                sc.nextLine();
                super.curarse();
                break;
        }

    }

    public void menuArquero() {
        try {
            Thread.sleep(1000); // Pausa de 1 segundo
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("""
                  ██████████████████████████████████████████████████████████████████                     \s
                ██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██                   \s
                ██░░████░░░░░░░░██████░░██████░░██████░░██████░░██████░░██████░░██░░██                   \s
                ██░░░░██░░░░░░░░██░░██░░░░██░░░░██░░██░░██░░░░░░██░░██░░██░░██░░██░░██                   \s
                ██░░░░██░░░░░░░░██████░░░░██░░░░██████░░██░░░░░░██████░░████░░░░██░░██                   \s
                ██░░░░██░░░░░░░░██░░██░░░░██░░░░██░░██░░██░░░░░░██░░██░░██░░██░░░░░░██                   \s
                ██░░██████░░██░░██░░██░░░░██░░░░██░░██░░██████░░██░░██░░██░░██░░██░░██                   \s
                ██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██                   \s
                  ██████████████████████████████████████████████████████████████████                     \s
                """);

        try {
            Thread.sleep(1000); // Pausa de 1 segundo
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("""
                  ████████████████████████████████████████████████████
                ██░░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██
                ██░░██░░██░░░░░░██░░░░██░░██████░░██████░░██░░░░░░██░░██
                ██░░░░░░██░░░░░░██░░░░██░░██░░░░░░██░░██░░██░░░░░░██░░██
                ██░░░░██░░░░░░░░████████░░██████░░██████░░██░░░░░░██░░██
                ██░░██░░░░░░░░░░██░░░░██░░██░░░░░░██░░██░░██░░░░░░░░░░██
                ██░░██████░░██░░██░░░░██░░██████░░██░░██░░██████░░██░░██
                ██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██
                  ████████████████████████████████████████████████████
                """);

        try {
            Thread.sleep(1000); // Pausa de 1 segundo
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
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
