import java.util.ArrayList;
import java.util.Random;

public abstract class Personatge {
    protected String nombreHeroe;
    protected int nivel = 1;
    protected int puntosVida = 10;
    protected int xp = 0;

    public Personatge(String nombreHeroe) {
        this.nombreHeroe = nombreHeroe;
    }

    public void dañoRecibido(int puntosDaño) {
        if (puntosDaño < puntosVida) {
            puntosVida = puntosVida - puntosDaño;
            System.out.println("Gran ataque! -" + puntosDaño);
            System.out.println(nombreHeroe + " tiene " + puntosVida + " puntos de vida.");
        } else {
            puntosVida = 0;
            System.out.println("Moriste G");
        }
    }

    protected void curarse() {
        Random rand = new Random();
        int puntosCuracion = rand.nextInt(10);
        if (puntosCuracion + puntosVida >= 10) {
            puntosVida = 10;
            System.out.println("Te has curado " + puntosCuracion + " puntos de vida!");
        } else {
            puntosVida = puntosVida + puntosCuracion;
            System.out.println("Te has curado " + puntosCuracion + " puntos de vida!");
        }

    }

    public void subidaNivel(int xp) {
        if (xp >= 3) {
            nivel++;
            System.out.println("SUBES DE NIVEL!!");
            xp = 0;
        }
    }

    public abstract void atacar(Personatge objectiu);

    public abstract void opciones(ArrayList<Personatge> arena);

}
