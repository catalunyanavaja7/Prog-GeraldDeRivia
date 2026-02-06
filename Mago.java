import java.util.ArrayList;
import java.util.Scanner;

public class Mago extends Personatge {
    private int mana = 5;

    public Mago(String nombreHeroe) {
        super(nombreHeroe);
    }

    @Override
    public void atacar(Personatge objectiu) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Tienes " + mana + " de mana");
        System.out.println("Cuanto mana quieres usar? max 3");
        int ataqueMana = sc.nextInt();

        if (ataqueMana <= 3) {
            if (ataqueMana <= mana) {
                mana = mana - ataqueMana;
                int daño = ataqueMana * super.nivel;
                objectiu.dañoRecibido(daño);
                asciiAtacar();


            } else {
                System.out.println("No tienes suficiente mana");
            }
        } else {
            System.out.println("Solo puedes usar maximo 3 de mana");
        }

    }

    public void meditar() {
        System.out.println("Ganas 2 de mana");
        mana = mana + 2;
        System.out.println("Tienes " + mana + " de mana");
    }

    @Override
    public void opciones(ArrayList<Personatge> arena) {

        asciiDibujo();

        menuMago();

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
            case 3:
                System.out.println("Recuperando mana oummmmmmmmmmmm oummmmmmmmmm...");
                meditar();
                sc.nextLine();
                sc.nextLine();
                break;
        }

    }

    public void menuMago() {
        try {
            Thread.sleep(1000); // Pausa de 1 segundo
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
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

        System.out.println("""
                  ██████████████████████████████████████████████████████     \s
                ██░░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██   \s
                ██░░██░░██░░░░░░████░░████░░██████░░██░░░░░░██░░██████░░██   \s
                ██░░░░░░██░░░░░░██░░██░░██░░██░░██░░████░░░░██░░██░░██░░██   \s
                ██░░░░██░░░░░░░░██░░░░░░██░░██████░░██░░██░░██░░██████░░██   \s
                ██░░░░░░██░░░░░░██░░░░░░██░░██░░██░░██░░░░████░░██░░██░░██   \s
                ██░░██░░██░░██░░██░░░░░░██░░██░░██░░██░░░░░░██░░██░░██░░██   \s
                ██░░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██   \s
                  ██████████████████████████████████████████████████████     \s
                """);
    }

    public void asciiDibujo() {
        System.out.println("""
                        ░░▒▒                                                                 \s
                        ▒▒▒▒                                                                 \s
                        ░░░░                                        ▒▒▒▒▒▒▒▒▒▒▒▒             \s
                                                                    ▒▒▒▒▒▒▒▒▒▒▒▒             \s
                        ▒▒▒▒                                    ▒▒▒▒▒▒▒▒▒▒▒▒    ▒▒▒▒         \s
                        ▒▒▒▒                                    ▒▒▒▒▒▒▒▒▒▒▒▒    ▒▒▒▒         \s
                                ▒▒▒▒                            ▒▒▒▒▒▒▒▒▒▒▒▒    ░░           \s
                                ▒▒▒▒                            ▒▒▒▒▒▒▒▒▒▒▒▒                 \s
                                                            ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒             \s
                                                            ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒             \s
                        ▓▓▓▓▓▓▓▓▓▓▓▓                        ████░░░░████████████             \s
                        ▓▓▓▓▓▓▓▓▓▓▓▓                        ████░░░░████████████             \s
                    ▓▓▓▓▓▓▓▓░░░░▓▓▓▓▓▓▓▓                ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▓▓▓▓▒▒▒▒         \s
                    ▓▓▓▓▓▓▓▓░░░░▓▓▓▓▓▓▓▓                ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒         \s
                    ░░░░▓▓▓▓░░░░▓▓▓▓░░░░                    ██▓▓░░░░██▓▓░░░░░░░░             \s
                    ░░░░▓▓▓▓░░░░▓▓▓▓░░░░                    ████░░░░████░░░░░░░░             \s
                        ░░░░░░░░░░░░                        ░░░░░░░░░░░░░░░░░░░░             \s
                        ░░░░░░░░░░░░                        ░░░░░░░░░░░░░░░░░░░░             \s
                            ████                                    ░░░░░░░░░░░░             \s
                            ████                        ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒         \s
                            ████                        ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒         \s
                            ████                        ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒         \s
                            ████                    ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     \s
                            ████                    ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     \s
                            ████                    ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     \s
                            ████                    ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     \s
                            ████                    ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     \s
                            ████                    ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒     \s
                            ████                ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒ \s
                            ████                ▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒ \s
                
                """);
    }

    public void asciiAtacar() {
        System.out.println("""
                          ░░                              ░░                   \s
                          ▒▒                              ░░                   \s
                          ██                              ▒▒                   \s
                          ██                              ▓▓                   \s
                        ░░██                              ▓▓                   \s
                        ▓▓▓▓░░                            ██                   \s
                      ░░▒▒▒▒▓▓                          ░░██                   \s
                ░░▒▒██▓▓░░░░▒▒▓▓██▓▓░░                  ▒▒▓▓░░                 \s
                    ░░▓▓░░░░▒▒▓▓░░                      ▓▓▓▓░░                 \s
                        ▓▓▒▒▓▓                          ▓▓▒▒▓▓                 \s
                        ▓▓▓▓░░                          ▓▓░░▓▓                 \s
                        ░░▓▓                          ░░▒▒░░▓▓                 \s
                          ██                          ▒▒░░░░▒▒░░               \s
                          ██                        ░░▒▒░░  ░░▓▓               \s
                          ▒▒                    ▒▒▓▓▒▒░░    ░░░░▓▓▒▒           \s
                                  ░░░░▓▓▓▓████▓▓▒▒░░░░          ░░▒▒▓▓████▓▓▒▒░░
                                            ░░▒▒▓▓▒▒░░          ░░▒▒▒▒         \s
                                                  ▒▒▒▒░░░░░░  ░░▓▓░░           \s
                                    ░░              ░░▒▒░░░░░░▓▓               \s
                                    ▒▒                ▓▓░░░░▒▒▒▒               \s
                                    ▓▓                ░░▒▒░░▒▒                 \s
                                    ██                  ▒▒░░▓▓                 \s
                                    ▓▓                  ▓▓▒▒▓▓                 \s
                                  ░░▓▓▓▓                ▓▓▒▒▒▒                 \s
                              ░░▒▒▒▒░░▒▒▓▓░░░░          ▒▒▓▓░░                 \s
                                ▓▓▒▒░░░░██░░            ░░██                   \s
                                  ▓▓▒▒▓▓░░                ▓▓                   \s
                                  ░░▓▓▒▒                  ██                   \s
                                    ██                    ▓▓                   \s
                                    ▓▓                    ▒▒                   \s
                                    ▓▓                    ░░                   \s
                                    ▒▒                                         \s
                
                """);
    }

}