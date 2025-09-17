package edu.upb.busca.mina.bl;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.Random;

/**
 * Núcleo funcional del Buscaminas.
 * Todas las funciones son puras: siempre crean y retornan un nuevo Tablero sin
 * mutar el Tablero recibido.
 */
public final class BuscaminasFuncional {

    private BuscaminasFuncional() {}

    /** Crea un tablero con minas aleatorias (seed para reproducibilidad). */
    public static Tablero generarTablero(int filas, int columnas, int minas, long seed) {
        validarDimensiones(filas, columnas, minas);

        // 1) grid vacío
        Celda[][] base = new Celda[filas][columnas];
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                base[r][c] = new Celda(false, 0, false, false);
            }
        }

        // 2) colocar minas
        Celda[][] conMinas = clonarGrid(base);
        Random rng = new Random(seed);
        int total = filas * columnas;
        int[] indices = new int[total];
        for (int i = 0; i < total; i++) indices[i] = i;
        // Fisher–Yates
        for (int i = total - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tmp = indices[i];
            indices[i] = indices[j];
            indices[j] = tmp;
        }
        for (int k = 0; k < minas; k++) {
            int idx = indices[k];
            int r = idx / columnas;
            int c = idx % columnas;
            conMinas[r][c] = new Celda(true, 0, false, false);
        }

        // 3) calcular números
        Celda[][] finalGrid = clonarGrid(conMinas);
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                Celda celda = finalGrid[r][c];
                if (!celda.esMina()) {
                    int n = contarMinasVecinas(conMinas, r, c);
                    finalGrid[r][c] = new Celda(false, n, false, false);
                }
            }
        }

        return new Tablero(finalGrid, filas, columnas, EstadoJuego.EN_CURSO);
    }

    /** Alterna una bandera en la celda dada (si no está revelada). */
    public static Tablero alternarBandera(Tablero tablero, int fila, int columna) {
        Objects.requireNonNull(tablero, "tablero");
        validarCoord(tablero, fila, columna);

        Celda actual = tablero.celdas()[fila][columna];
        if (actual.estaRevelada()) return tablero; // no se puede marcar si ya está revelada

        Celda[][] nuevo = clonarGrid(tablero.celdas());
        nuevo[fila][columna] = new Celda(
                actual.esMina(),
                actual.minasVecinas(),
                actual.estaRevelada(),
                !actual.tieneBandera()
        );
        // estado no cambia aquí
        return new Tablero(nuevo, tablero.filas(), tablero.columnas(), tablero.estado());
    }

    /** Revela una celda (y expande en cascada si tiene 0 minas vecinas). */
    public static Tablero revelarCelda(Tablero tablero, int fila, int columna) {
        Objects.requireNonNull(tablero, "tablero");
        validarCoord(tablero, fila, columna);
        if (tablero.estado() != EstadoJuego.EN_CURSO) return tablero;

        Celda[][] grid = tablero.celdas();
        Celda target = grid[fila][columna];

        // no hacer nada si ya está revelada o tiene bandera
        if (target.estaRevelada() || target.tieneBandera()) return tablero;

        Celda[][] nuevo = clonarGrid(grid);

        if (target.esMina()) {
            // revelar todas las minas -> PERDIDO
            for (int r = 0; r < tablero.filas(); r++) {
                for (int c = 0; c < tablero.columnas(); c++) {
                    Celda cel = nuevo[r][c];
                    if (!cel.estaRevelada() && cel.esMina()) {
                        nuevo[r][c] = new Celda(true, cel.minasVecinas(), true, cel.tieneBandera());
                    }
                }
            }
            return new Tablero(nuevo, tablero.filas(), tablero.columnas(), EstadoJuego.PERDIDO);
        }

        // BFS para revelar zonas de 0s + su frontera numérica
        Deque<int[]> q = new ArrayDeque<>();
        boolean[][] visit = new boolean[tablero.filas()][tablero.columnas()];
        q.add(new int[]{fila, columna});
        visit[fila][columna] = true;

        while (!q.isEmpty()) {
            int[] rc = q.removeFirst();
            int r = rc[0], c = rc[1];
            Celda cel = nuevo[r][c];
            // revela siempre al sacarla de la cola
            if (!cel.estaRevelada()) {
                nuevo[r][c] = new Celda(cel.esMina(), cel.minasVecinas(), true, false);
            }
            if (cel.minasVecinas() == 0) {
                // en celdas "0" expandimos a vecinos no revelados ni visitados y sin bandera
                for (int rr = r - 1; rr <= r + 1; rr++) {
                    for (int cc = c - 1; cc <= c + 1; cc++) {
                        if (rr == r && cc == c) continue;
                        if (dentro(rr, cc, tablero)) {
                            Celda vecino = nuevo[rr][cc];
                            if (!visit[rr][cc] && !vecino.estaRevelada() && !vecino.tieneBandera() && !vecino.esMina()) {
                                visit[rr][cc] = true;
                                q.add(new int[]{rr, cc});
                            }
                        }
                    }
                }
            }
        }

        EstadoJuego estado = calcularEstadoTrasRevelar(nuevo, tablero.filas(), tablero.columnas());
        return new Tablero(nuevo, tablero.filas(), tablero.columnas(), estado);
    }

    /** Reglas de victoria: si todas las celdas NO mina están reveladas => GANADO. */
    private static EstadoJuego calcularEstadoTrasRevelar(Celda[][] grid, int filas, int columnas) {
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                Celda cel = grid[r][c];
                if (!cel.esMina() && !cel.estaRevelada()) {
                    return EstadoJuego.EN_CURSO;
                }
            }
        }
        return EstadoJuego.GANADO;
    }

    /** Cuenta minas vecinas alrededor de (fila, columna). */
    public static int contarMinasVecinas(Celda[][] celdas, int fila, int columna) {
        int filas = celdas.length;
        int columnas = celdas[0].length;
        int contador = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int vecinoFila = fila + i;
                int vecinoColumna = columna + j;
                if (i == 0 && j == 0) continue;
                if (vecinoFila >= 0 && vecinoFila < filas && vecinoColumna >= 0 && vecinoColumna < columnas) {
                    if (celdas[vecinoFila][vecinoColumna].esMina()) {
                        contador++;
                    }
                }
            }
        }
        return contador;
    }

    /** Utilidades */
    private static void validarDimensiones(int filas, int columnas, int minas) {
        if (filas <= 0 || columnas <= 0) throw new IllegalArgumentException("Dimensiones inválidas");
        int total = filas * columnas;
        if (minas < 0 || minas >= total) throw new IllegalArgumentException("Número de minas inválido");
    }

    private static void validarCoord(Tablero t, int fila, int columna) {
        if (fila < 0 || fila >= t.filas() || columna < 0 || columna >= t.columnas()) {
            throw new IllegalArgumentException("Coordenadas fuera del tablero");
        }
    }

    private static boolean dentro(int r, int c, Tablero t) {
        return r >= 0 && r < t.filas() && c >= 0 && c < t.columnas();
    }

    private static Celda[][] clonarGrid(Celda[][] src) {
        int filas = src.length;
        int columnas = src[0].length;
        Celda[][] copia = new Celda[filas][columnas];
        for (int r = 0; r < filas; r++) {
            System.arraycopy(src[r], 0, copia[r], 0, columnas);
        }
        return copia;
    }
}
