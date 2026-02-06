import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Personatge> arena = new ArrayList<>();

        arena.add(new Guerrero("Guerrero Leo (chad)"));
        arena.add(new Arquero("Arquero Hernan"));
        arena.add(new Mago("Mago Asura"));

        while (arena.size() > 1) {
            for (int i = 0; i < arena.size(); i++) {
                arena.get(i).opciones(arena);
            }
        }

        System.out.println("GANADOR --->" + arena.get(0).nombreHeroe);



    }
}
