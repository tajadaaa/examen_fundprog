import java.util.Random;
import java.util.Scanner;

public class reto2 {
    static int filas = 8;
    static int columnas = 7;
    
    // niveles de suciedad 0-4
    static int[][] mapaSuciedad = new int[filas][columnas]; 
    static boolean[][] esMueble = new boolean[filas][columnas];

    // Simbología 
    static final String ASPIRADORA = "(A)";
    static final String MUEBLE_STR = "MMM";
    static final String NIVEL_0 = " . "; // Limpio
    static final String NIVEL_1 = " .:"; // Poco sucio
    static final String NIVEL_2 = " :."; // Medio
    static final String NIVEL_3 = "000"; // Sucio
    static final String NIVEL_4 = "***"; // Muy sucio (PDF)

    // Estado del Robot
    static int posX = 0, posY = 0;
    static int pasos = 0;
    static int bateria = 300;     // Capacidad
    static int bolsaActual = 0;   
    static int capacidadBolsa = 20;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        inicializarSuperficie();
        
        System.out.println("=== SIMULADOR ASPIRADORA v2.0 ===");
        System.out.println("Instrucciones de GUIADO:");
        System.out.println("- Presiona [ENTER] para movimiento automático (aleatorio).");
        System.out.println("- Escribe [w, a, s, d] y Enter para guiar manualmente.");
        System.out.println("-------------------------------------------------------");

        // Bucle Principal
        while (bateria > 0 && haySuciedad()) {
            verificarBolsa();
            limpiarZonaActual();
            imprimirEstado();
            System.out.print("Mover > ");
            String input = scanner.nextLine().toLowerCase();

            if (input.equals("w") || input.equals("a") || input.equals("s") || input.equals("d")) {
                moverManual(input);
            } else {
                moverAleatorio();  
            }

            // Consumo
            bateria--;
            pasos++;
        }

        imprimirResultadoFinal();
        scanner.close();
    }

    // INICIO
    static void inicializarSuperficie() {
        Random rand = new Random();
        posX = 0; posY = 0;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if ((i == 2 && j == 2) || (i == 4 && j > 3)) {
                    esMueble[i][j] = true;
                    mapaSuciedad[i][j] = 0;
                } else {
                    esMueble[i][j] = false;
                    mapaSuciedad[i][j] = rand.nextInt(4) + 1; 
                }
            }
        }
        mapaSuciedad[posX][posY] = 0;
    }

    // --- LÓGICA DE LIMPIEZA ---
    static void limpiarZonaActual() {
        if (mapaSuciedad[posX][posY] > 0) {
            mapaSuciedad[posX][posY]--; 
            bolsaActual++; 
            System.out.println(">> Limpiando... Nivel bajó a " + mapaSuciedad[posX][posY]);
        }
    }

    static boolean haySuciedad() {
        for (int[] fila : mapaSuciedad) {
            for (int celda : fila) {
                if (celda > 0) return true;
            }
        }
        return false;
    }

    // --- MOVIMIENTOS ---
    static void moverAleatorio() {
        Random rand = new Random();
        int dir = rand.nextInt(4);
        int dx = 0, dy = 0;

        if (dir == 0) dx = -1;      // Arriba
        else if (dir == 1) dx = 1;  // Abajo
        else if (dir == 2) dy = -1; // Izq
        else if (dir == 3) dy = 1;  // Der
        
        intentarMover(posX + dx, posY + dy);
    }

    static void moverManual(String comando) {
        int dx = 0, dy = 0;
        if (comando.equals("w")) dx = -1;
        if (comando.equals("s")) dx = 1;
        if (comando.equals("a")) dy = -1;
        if (comando.equals("d")) dy = 1;
        
        System.out.println(">> GUIADO MANUAL ACTIVADO");
        intentarMover(posX + dx, posY + dy);
    }

    static void intentarMover(int nx, int ny) {
        // Validar límites y muebles
        if (nx >= 0 && nx < filas && ny >= 0 && ny < columnas && !esMueble[nx][ny]) {
            posX = nx;
            posY = ny;
        } else {
            System.out.println(">> ¡Golpe contra pared o mueble!");
        }
    }

    // --- EXTRAS ---
    static void verificarBolsa() {
        if (bolsaActual >= capacidadBolsa) {
            System.out.println("\n*** BOLSA LLENA (" + bolsaActual + ") *** VACIANDO...");
            bolsaActual = 0;
        }
    }

    static void imprimirEstado() {
        System.out.println("\nBatería: " + bateria + " | Bolsa: " + bolsaActual + "/" + capacidadBolsa);
        System.out.println("+---------------------------+");
        for (int i = 0; i < filas; i++) {
            System.out.print("|");
            for (int j = 0; j < columnas; j++) {
                if (i == posX && j == posY) {
                    System.out.print(ASPIRADORA);
                } else if (esMueble[i][j]) {
                    System.out.print(MUEBLE_STR);
                } else {
                    // Visualizar según nivel de suciedad
                    switch (mapaSuciedad[i][j]) {
                        case 0: System.out.print(NIVEL_0); break;
                        case 1: System.out.print(NIVEL_1); break;
                        case 2: System.out.print(NIVEL_2); break;
                        case 3: System.out.print(NIVEL_3); break;
                        case 4: System.out.print(NIVEL_4); break;
                    }
                }
            }
            System.out.println("|");
        }
        System.out.println("+---------------------------+");
    }

    static void imprimirResultadoFinal() {
        System.out.println("--- FIN DEL PROCESO ---");
        if (!haySuciedad()) System.out.println("¡SUPERFICIE COMPLETAMENTE LIMPIA!");
        else System.out.println("Se acabó la batería.");
        System.out.println("Pasos totales: " + pasos);
    }
}
