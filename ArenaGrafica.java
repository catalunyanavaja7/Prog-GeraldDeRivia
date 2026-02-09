import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ArenaGrafica extends JFrame {
    private ArrayList<Personatge> arena;
    private JTextArea areaTexto;
    private JPanel panelPersonajes;
    private int turnoActual = 0;
    private boolean combateActivo = false;

    public ArenaGrafica() {
        // Configurar ventana
        setTitle("🗡️ ARENA DE BATALLA 🗡️");
        setSize(1000, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(30, 30, 30));

        // Inicializar arena
        arena = new ArrayList<>();
        arena.add(new Guerrero("Guerrero Leo (chad)"));
        arena.add(new Arquero("Arquero Hernan"));
        arena.add(new Mago("Mago Asura"));

        // === PANEL SUPERIOR - LOG DE COMBATE ===
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(30, 30, 30));

        JLabel tituloLog = new JLabel("📜 LOG DE COMBATE");
        tituloLog.setForeground(Color.YELLOW);
        tituloLog.setFont(new Font("Monospaced", Font.BOLD, 16));
        tituloLog.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        panelSuperior.add(tituloLog, BorderLayout.NORTH);

        areaTexto = new JTextArea(12, 50);
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Consolas", Font.PLAIN, 13));
        areaTexto.setBackground(Color.BLACK);
        areaTexto.setForeground(new Color(0, 255, 0));
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaTexto);
        scroll.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 2));
        panelSuperior.add(scroll, BorderLayout.CENTER);

        add(panelSuperior, BorderLayout.NORTH);

        // === PANEL CENTRAL - PERSONAJES ===
        panelPersonajes = new JPanel();
        panelPersonajes.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        panelPersonajes.setBackground(new Color(40, 40, 40));
        add(panelPersonajes, BorderLayout.CENTER);

        // === PANEL INFERIOR - CONTROLES ===
        JPanel panelControles = new JPanel();
        panelControles.setLayout(new FlowLayout());
        panelControles.setBackground(new Color(30, 30, 30));

        JButton btnIniciarCombate = new JButton("⚔️ INICIAR COMBATE");
        JButton btnSiguienteTurno = new JButton("➡️ SIGUIENTE TURNO");
        JButton btnReiniciar = new JButton("🔄 REINICIAR");

        estilizarBoton(btnIniciarCombate, new Color(200, 50, 50));
        estilizarBoton(btnSiguienteTurno, new Color(50, 150, 50));
        estilizarBoton(btnReiniciar, new Color(50, 100, 200));

        btnIniciarCombate.addActionListener(e -> iniciarCombate());
        btnSiguienteTurno.addActionListener(e -> {
            if (combateActivo) {
                siguienteTurno();
            } else {
                log("⚠️ Debes iniciar el combate primero!");
            }
        });
        btnReiniciar.addActionListener(e -> reiniciar());

        panelControles.add(btnIniciarCombate);
        panelControles.add(btnSiguienteTurno);
        panelControles.add(btnReiniciar);

        add(panelControles, BorderLayout.SOUTH);

        // Inicializar vista
        actualizarVista();
        log("=== BIENVENIDO A LA ARENA ===");
        log("Presiona 'INICIAR COMBATE' para comenzar");
        log("Guerreros presentes: " + arena.size());

        setVisible(true);
    }

    private void estilizarBoton(JButton boton, Color color) {
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                boton.setBackground(color);
            }
        });
    }

    private void actualizarVista() {
        panelPersonajes.removeAll();

        for (int i = 0; i < arena.size(); i++) {
            Personatge p = arena.get(i);
            JPanel carta = crearCartaPersonaje(p, i);
            panelPersonajes.add(carta);
        }

        panelPersonajes.revalidate();
        panelPersonajes.repaint();
    }

    private JPanel crearCartaPersonaje(Personatge p, int indice) {
        JPanel carta = new JPanel();
        carta.setLayout(new BoxLayout(carta, BoxLayout.Y_AXIS));
        carta.setPreferredSize(new Dimension(250, 400));

        // Color según tipo
        Color colorFondo, colorBorde;
        String emoji;
        if (p instanceof Guerrero) {
            colorFondo = new Color(100, 30, 30);
            colorBorde = new Color(200, 50, 50);
            emoji = "⚔️";
        } else if (p instanceof Arquero) {
            colorFondo = new Color(30, 80, 30);
            colorBorde = new Color(50, 150, 50);
            emoji = "🏹";
        } else {
            colorFondo = new Color(30, 30, 100);
            colorBorde = new Color(80, 80, 200);
            emoji = "🔮";
        }

        carta.setBackground(colorFondo);

        // Borde especial si es su turno
        if (combateActivo && turnoActual == indice) {
            carta.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.CYAN, 4),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
        } else {
            carta.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(colorBorde, 2),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
        }

        // Emoji tipo
        JLabel lblEmoji = new JLabel(emoji);
        lblEmoji.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        lblEmoji.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Nombre
        JLabel lblNombre = new JLabel(p.nombreHeroe);
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setFont(new Font("Arial", Font.BOLD, 16));
        lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Tipo
        String tipo = p instanceof Guerrero ? "GUERRERO" :
                p instanceof Arquero ? "ARQUERO" : "MAGO";
        JLabel lblTipo = new JLabel(tipo);
        lblTipo.setForeground(Color.LIGHT_GRAY);
        lblTipo.setFont(new Font("Arial", Font.PLAIN, 12));
        lblTipo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Estadísticas
        JPanel panelStats = new JPanel();
        panelStats.setLayout(new BoxLayout(panelStats, BoxLayout.Y_AXIS));
        panelStats.setBackground(new Color(0, 0, 0, 100));
        panelStats.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblVida = new JLabel("❤️ Vida: " + p.puntosVida + "/10");
        lblVida.setForeground(Color.WHITE);
        lblVida.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel lblNivel = new JLabel("⭐ Nivel: " + p.nivel);
        lblNivel.setForeground(Color.YELLOW);
        lblNivel.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel lblXP = new JLabel("✨ XP: " + p.xp + "/3");
        lblXP.setForeground(Color.CYAN);
        lblXP.setFont(new Font("Arial", Font.PLAIN, 12));

        panelStats.add(lblVida);
        panelStats.add(Box.createVerticalStrut(5));
        panelStats.add(lblNivel);
        panelStats.add(Box.createVerticalStrut(5));
        panelStats.add(lblXP);

        // Botón de acción
        JButton btnAccion = new JButton("🎯 ACTUAR");
        btnAccion.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAccion.setBackground(colorBorde);
        btnAccion.setForeground(Color.WHITE);
        btnAccion.setFont(new Font("Arial", Font.BOLD, 12));
        btnAccion.setFocusPainted(false);

        if (combateActivo && turnoActual == indice) {
            btnAccion.setEnabled(true);
            btnAccion.addActionListener(e -> mostrarMenuAcciones(indice));
        } else {
            btnAccion.setEnabled(false);
        }

        // Agregar componentes
        carta.add(lblEmoji);
        carta.add(Box.createVerticalStrut(10));
        carta.add(lblNombre);
        carta.add(Box.createVerticalStrut(5));
        carta.add(lblTipo);
        carta.add(Box.createVerticalStrut(15));
        carta.add(panelStats);
        carta.add(Box.createVerticalStrut(15));
        carta.add(btnAccion);

        return carta;
    }

    private void iniciarCombate() {
        combateActivo = true;
        turnoActual = 0;
        log("\n" + "=".repeat(50));
        log("⚔️ ¡COMBATE INICIADO! ⚔️");
        log("=".repeat(50));
        log("Turno de: " + arena.get(turnoActual).nombreHeroe);
        actualizarVista();
    }

    private void mostrarMenuAcciones(int indice) {
        Personatge personaje = arena.get(indice);

        String[] opciones;
        if (personaje instanceof Guerrero) {
            opciones = new String[]{"⚔️ Atacar", "❤️ Curarse", "💪 Grito de Guerra"};
        } else if (personaje instanceof Mago) {
            opciones = new String[]{"🔮 Atacar", "❤️ Curarse", "🧘 Meditar"};
        } else {
            opciones = new String[]{"🏹 Atacar", "❤️ Curarse"};
        }

        String seleccion = (String) JOptionPane.showInputDialog(
                this,
                personaje.nombreHeroe + " - ¿Qué acción realizar?",
                "Turno de " + personaje.nombreHeroe,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion != null) {
            log("\n--- " + personaje.nombreHeroe + " ---");

            if (seleccion.contains("Atacar")) {
                seleccionarObjetivo(indice);
            } else if (seleccion.contains("Curarse")) {
                personaje.curarse();
                log("💚 " + personaje.nombreHeroe + " se cura!");
                log("Vida actual: " + personaje.puntosVida);
                siguienteTurno();
            } else if (seleccion.contains("Grito de Guerra")) {
                ((Guerrero) personaje).critDeGuerra();
                log("💪 " + personaje.nombreHeroe + " usa Grito de Guerra!");
                siguienteTurno();
            } else if (seleccion.contains("Meditar")) {
                ((Mago) personaje).meditar();
                log("🧘 " + personaje.nombreHeroe + " medita...");
                siguienteTurno();
            }
        }
    }

    private void seleccionarObjetivo(int atacante) {
        Personatge agresor = arena.get(atacante);

        // Crear lista de objetivos (todos menos el atacante)
        ArrayList<String> nombresObjetivos = new ArrayList<>();
        ArrayList<Integer> indicesObjetivos = new ArrayList<>();

        for (int i = 0; i < arena.size(); i++) {
            if (i != atacante) {
                nombresObjetivos.add(arena.get(i).nombreHeroe + " (HP: " + arena.get(i).puntosVida + ")");
                indicesObjetivos.add(i);
            }
        }

        String[] opciones = nombresObjetivos.toArray(new String[0]);

        String seleccion = (String) JOptionPane.showInputDialog(
                this,
                "¿A quién atacar?",
                "Seleccionar Objetivo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        if (seleccion != null) {
            int indiceEnLista = nombresObjetivos.indexOf(seleccion);
            int indiceReal = indicesObjetivos.get(indiceEnLista);
            realizarAtaque(atacante, indiceReal);
        }
    }

    private void realizarAtaque(int atacante, int objetivo) {
        Personatge agresor = arena.get(atacante);
        Personatge victima = arena.get(objetivo);

        int vidaAntes = victima.puntosVida;

        log("⚔️ " + agresor.nombreHeroe + " ataca a " + victima.nombreHeroe + "!");

        // Redirigir System.out para capturar mensajes
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream old = System.out;
        System.setOut(ps);

        agresor.atacar(victima);

        System.out.flush();
        System.setOut(old);
        String output = baos.toString();

        // Mostrar salida en el log
        for (String linea : output.split("\n")) {
            if (!linea.trim().isEmpty()) {
                log(linea);
            }
        }

        // XP y nivel
        agresor.xp++;
        agresor.subidaNivel(agresor.xp);

        // Eliminar si murió
        if (victima.puntosVida <= 0) {
            log("💀 " + victima.nombreHeroe + " ha sido ELIMINADO!");
            arena.remove(objetivo);

            if (turnoActual >= arena.size()) {
                turnoActual = 0;
            }
        }

        verificarGanador();
        siguienteTurno();
    }

    private void siguienteTurno() {
        if (arena.size() > 1) {
            turnoActual = (turnoActual + 1) % arena.size();
            log("\n➡️ Turno de: " + arena.get(turnoActual).nombreHeroe);
            actualizarVista();
        }
    }

    private void verificarGanador() {
        if (arena.size() == 1) {
            combateActivo = false;
            Personatge ganador = arena.get(0);

            log("\n" + "=".repeat(50));
            log("🏆🏆🏆 ¡VICTORIA! 🏆🏆🏆");
            log("GANADOR: " + ganador.nombreHeroe);
            log("Nivel: " + ganador.nivel + " | Vida: " + ganador.puntosVida);
            log("=".repeat(50));

            JOptionPane.showMessageDialog(
                    this,
                    "🏆 " + ganador.nombreHeroe + " ha ganado la batalla! 🏆\n" +
                            "Nivel: " + ganador.nivel + " | Vida restante: " + ganador.puntosVida,
                    "¡VICTORIA!",
                    JOptionPane.INFORMATION_MESSAGE
            );

            actualizarVista();
        }
    }

    private void reiniciar() {
        arena.clear();
        arena.add(new Guerrero("Guerrero Leo (chad)"));
        arena.add(new Arquero("Arquero Hernan"));
        arena.add(new Mago("Mago Asura"));

        combateActivo = false;
        turnoActual = 0;

        areaTexto.setText("");
        log("=== ARENA REINICIADA ===");
        log("Presiona 'INICIAR COMBATE' para comenzar");

        actualizarVista();
    }

    private void log(String mensaje) {
        areaTexto.append(mensaje + "\n");
        areaTexto.setCaretPosition(areaTexto.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ArenaGrafica());
    }
}