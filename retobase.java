import java.util.Random;

public class RetoBase {
    
    // RETO 1: Definir e implementar la superficie (8x7)
    static int filas = 8;
    static int columnas = 7;
    static String[][] superficie = new String[filas][columnas];
    
    // Variables
    static int posX = 0, posY = 0;
    static int pasos = 0;         
    static int suciedadRestante = 0; 

    // Símbolos 
    static final String ASPIRADORA = "(A)";
    static final String SUCIO = " X ";
    static final String LIMPIO = " . ";

    public static void main(String[] args) {
        inicializarSuperficie();
        
        System.out.println("--- INICIO DEL ASPIRADO ---");
        imprimirSuperficie();

        // Bucle principal: Continúa mientras quede suciedad
        while (suciedadRestante > 0) {
            
            // RETO 3: Capacidad de limpiar la superficie
            //  "cuando pase sobre una zona sucia, esta pase a estar limpia"
            limpiarZonaActual();
            
            // RETO 2: Movimiento aleatorio
            // [cite: 27] "Coloque la aspiradora... y dótela de movimiento"
            moverAspiradora();
            
            // Visualización paso a paso
            imprimirSuperficie();
            
            try { Thread.sleep(200); } catch (InterruptedException e) {}
        }

        System.out.println("--- LIMPIEZA TERMINADA ---");
        // RETO 4: Mostrar cuántos pasos tomó
        //  "saber cuántos pasos le toma terminar de limpiar"
        System.out.println("Total de pasos realizados: " + pasos);
    }

    static void inicializarSuperficie() {
        // Llenamos todo de suciedad inicialmente
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                superficie[i][j] = SUCIO;
                suciedadRestante++;
            }
        }
        // Colocamos la aspiradora en una posición inicial (ej. 0,0)
        posX = 0; 
        posY = 0;
    }

    static void limpiarZonaActual() {
        // Si la zona actual está sucia, la limpiamos y restamos del contador global
        if (superficie[posX][posY].equals(SUCIO)) {
            superficie[posX][posY] = LIMPIO;
            suciedadRestante--;
        }
    }

    static void moverAspiradora() {
        Random aleatorio = new Random();
        int direccion = aleatorio.nextInt(4); // 0-3
        
        int nuevaX = posX;
        int nuevaY = posY;

        // RETO 2: Movimiento aleatorio en las cuatro direcciones
        // [cite: 28] "El movimiento es aleatorio en las cuatro direcciones"
        if (direccion == 0) nuevaX--;      // Arriba
        else if (direccion == 1) nuevaX++; // Abajo
        else if (direccion == 2) nuevaY--; // Izquierda
        else if (direccion == 3) nuevaY++; // Derecha

        // RETO 2: Límites
        //  "limitada únicamente por las cuatro paredes"
        if (nuevaX >= 0 && nuevaX < filas && nuevaY >= 0 && nuevaY < columnas) {
            posX = nuevaX;
            posY = nuevaY;
            pasos++; // Solo contamos pasos si se movió efectivamente (o intentó moverse)
        }
    }

    static void imprimirSuperficie() {
        // Dibujamos el tablero
        System.out.println("\nPasos: " + pasos + " | Suciedad: " + suciedadRestante);
        System.out.println("+---------------------------+"); // Borde ajustado a 7 columnas
        
        for (int i = 0; i < filas; i++) {
            System.out.print("|");
            for (int j = 0; j < columnas; j++) {
                if (i == posX && j == posY) {
                    System.out.print(ASPIRADORA);
                } else {
                    System.out.print(superficie[i][j]);
                }
            }
            System.out.println("|");
        }
        System.out.println("+---------------------------+");
    }
}
