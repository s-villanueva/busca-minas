package edu.upb.busca.mina;

import edu.upb.busca.mina.bl.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.function.BiConsumer;

/** Tablero con degradado de fondo y colores más vivos. */
public class JPanelJuego extends JPanel implements MouseListener {

    // Estado
    private int filas, columnas, minas;
    private Tablero estadoActual;
    private int hoverFila = -1, hoverCol = -1;
    private BiConsumer<Integer,Integer> flagListener;

    // Paleta del tablero
    private static final Color BG_TOP    = new Color(248,250,255);   // degradado superior
    private static final Color BG_BOTTOM = new Color(235,240,250);   // degradado inferior
    private static final Color COLOR_CELDA_CUBIERTA = new Color(222, 226, 235);
    private static final Color COLOR_CELDA_REVELADA = new Color(244, 246, 250);
    private static final Color COLOR_MINA           = new Color(30, 34, 43);
    private static final Color COLOR_BANDERA        = new Color(214, 62, 62);
    private static final Color COLOR_BORDE          = new Color(190, 196, 210);
    private static final Color COLOR_BISEL_ALTO     = new Color(255,255,255,140);
    private static final Color COLOR_BISEL_BAJO     = new Color(0,0,0,40);
    private static final Font  FUENTE_NUMERO        = new Font("Arial", Font.BOLD, 18);

    public JPanelJuego(int filas, int columnas, int minas) {
        setDoubleBuffered(true);
        this.filas = filas; this.columnas = columnas; this.minas = minas;
        this.estadoActual = BuscaminasFuncional.generarTablero(filas, columnas, minas, System.nanoTime());
        addMouseListener(this);

        // Hover highlight
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override public void mouseMoved(MouseEvent e) {
                int s = Math.min(getWidth() / estadoActual.columnas(), getHeight() / estadoActual.filas());
                int x = e.getX(), y = e.getY();
                if (x >= 0 && x < estadoActual.columnas() * s && y >= 0 && y < estadoActual.filas() * s) {
                    hoverFila = y / s; hoverCol = x / s;
                } else hoverFila = hoverCol = -1;
                repaint();
            }
        });

        emitirFlags(); // inicia contador (0)
    }

    /** Listener para notificar (banderas colocadas, total). */
    public void setFlagListener(BiConsumer<Integer,Integer> listener) {
        this.flagListener = listener;
        emitirFlags();
    }
    private void emitirFlags() {
        if (flagListener != null) flagListener.accept(contarBanderas(estadoActual), minas);
    }

    /** Reinicia el tablero con nuevos parámetros. */
    public void nuevoJuego(int filas, int columnas, int minas) {
        this.filas = filas; this.columnas = columnas; this.minas = minas;
        this.estadoActual = BuscaminasFuncional.generarTablero(filas, columnas, minas, System.nanoTime());
        revalidate(); repaint(); emitirFlags();
    }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // ⬇ Fondo con degradado
            g2.setPaint(new GradientPaint(0, 0, BG_TOP, 0, getHeight(), BG_BOTTOM));
            g2.fillRect(0, 0, getWidth(), getHeight());

            int s = Math.min(getWidth() / estadoActual.columnas(), getHeight() / estadoActual.filas());
            FontMetrics fmNum = g2.getFontMetrics(FUENTE_NUMERO);
            dibujarTablero(g2, estadoActual, s, fmNum);
        } finally {
            g2.dispose();
        }
    }

    /** Dibuja celdas con look suavizado. */
    private void dibujarTablero(Graphics2D g2, Tablero t, int s, FontMetrics fm) {
        int ancho = s * t.columnas(), alto = s * t.filas();
        g2.setColor(new Color(0,0,0,30)); g2.drawRect(0,0,ancho,alto); // marco

        for (int r=0; r<t.filas(); r++) for (int c=0; c<t.columnas(); c++) {
            Celda cel = t.celdas()[r][c];
            int x=c*s, y=r*s;

            if (!cel.estaRevelada()) {
                g2.setColor(COLOR_CELDA_CUBIERTA); g2.fillRect(x,y,s,s);
                g2.setColor(COLOR_BISEL_ALTO); g2.drawLine(x,y,x+s-1,y); g2.drawLine(x,y,x,y+s-1);
                g2.setColor(COLOR_BISEL_BAJO); g2.drawLine(x,y+s-1,x+s-1,y+s-1); g2.drawLine(x+s-1,y,x+s-1,y+s-1);
                if (cel.tieneBandera()) dibujarBandera(g2,x,y,s);
            } else {
                g2.setColor(COLOR_CELDA_REVELADA); g2.fillRect(x,y,s,s);
                if (cel.esMina()) {
                    g2.setColor(COLOR_MINA); g2.fillOval(x+s/4,y+s/4,s/2,s/2);
                } else if (cel.minasVecinas()>0) {
                    String n = String.valueOf(cel.minasVecinas());
                    g2.setFont(FUENTE_NUMERO);
                    // sombra
                    g2.setColor(new Color(255,255,255,140));
                    int cx = x + (s - fm.stringWidth(n))/2 + 1;
                    int cy = y + (s + fm.getAscent())/2 - 2 + 1;
                    g2.drawString(n,cx,cy);
                    // número
                    g2.setColor(colorNumero(cel.minasVecinas()));
                    cx = x + (s - fm.stringWidth(n))/2;
                    cy = y + (s + fm.getAscent())/2 - 2;
                    g2.drawString(n,cx,cy);
                }
            }
            g2.setColor(COLOR_BORDE); g2.drawRect(x,y,s,s);
        }

        // Hover (si no está revelada)
        if (hoverFila>=0 && hoverCol>=0 && !t.celdas()[hoverFila][hoverCol].estaRevelada()) {
            int hx=hoverCol*s, hy=hoverFila*s;
            Stroke old = g2.getStroke();
            g2.setColor(new Color(0,120,215,120));
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawRect(hx+2,hy+2,s-4,s-4);
            g2.setStroke(old);
        }
    }

    /** Dibuja banderita vectorial. */
    private void dibujarBandera(Graphics g, int x, int y, int s) {
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int m = Math.max(2, s/10), paloX = x + s/3, topY = y + m, botY = y + s - m;

            g2.setStroke(new BasicStroke(Math.max(2f, s/18f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(80,80,80)); g2.drawLine(paloX, topY, paloX, botY);

            int triAlt = s/3, triAncho = s/2;
            Polygon tri = new Polygon(new int[]{paloX, paloX+triAncho, paloX},
                    new int[]{topY,  topY + triAlt/2, topY + triAlt}, 3);
            g2.setColor(COLOR_BANDERA); g2.fillPolygon(tri);
            g2.setColor(new Color(120,0,0)); g2.drawPolygon(tri);

            int baseW = s/4, baseH = Math.max(3, s/18);
            g2.setColor(new Color(100,100,100));
            g2.fillRoundRect(paloX - baseW/2, botY - baseH, baseW, baseH, baseH/2, baseH/2);
        } finally { g2.dispose(); }
    }

    /** Paleta para números 1..8. */
    private Color colorNumero(int n) {
        return switch (n) {
            case 1 -> new Color(48, 84, 150);
            case 2 -> new Color(46, 125, 50);
            case 3 -> new Color(198, 40, 40);
            case 4 -> new Color(123, 31, 162);
            case 5 -> new Color(230, 81, 0);
            case 6 -> new Color(0, 121, 107);
            case 7 -> new Color(142, 36, 170);
            default -> new Color(33, 33, 33);
        };
    }

    // ---- lógica de interacción (igual que ya tenías) ----
    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mousePressed(MouseEvent e) {
        if (estadoActual.estado()!=EstadoJuego.EN_CURSO) return;
        int s = Math.min(getWidth() / estadoActual.columnas(), getHeight() / estadoActual.filas());
        int x=e.getX(), y=e.getY();
        if (x<0 || y<0 || x>=estadoActual.columnas()*s || y>=estadoActual.filas()*s) return;

        int fila = y/s, col = x/s;
        if (SwingUtilities.isLeftMouseButton(e)) {
            estadoActual = BuscaminasFuncional.revelarCelda(estadoActual, fila, col);
            repaint();
        } else if (SwingUtilities.isRightMouseButton(e)) {
            estadoActual = BuscaminasFuncional.alternarBandera(estadoActual, fila, col);
            repaint(col*s, fila*s, s, s);
            emitirFlags();
        }

        if (estadoActual.estado()==EstadoJuego.PERDIDO) {
            JOptionPane.showMessageDialog(this, "¡Has perdido!", "Fin del juego", JOptionPane.ERROR_MESSAGE);
            repaint();
        } else if (estadoActual.estado()==EstadoJuego.GANADO) {
            JOptionPane.showMessageDialog(this, "¡Has ganado!", "¡Felicidades!", JOptionPane.INFORMATION_MESSAGE);
            repaint();
        }
    }
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    private int contarBanderas(Tablero t) {
        int cnt=0;
        for (int r=0;r<t.filas();r++) for (int c=0;c<t.columnas();c++)
            if (t.celdas()[r][c].tieneBandera()) cnt++;
        return cnt;
    }
}
