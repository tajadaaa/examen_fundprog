import java.util.Random;

public class reto1{
    static int filas = 8;
    static int columnas = 7;
    static String[][] superficie = new String[filas][columnas];

    // Símbolos
    static final String ASPIRADORA = "(A)";
    static final String SUCIO = " X ";
    static final String LIMPIO = " . ";
    static final String MUEBLE = "MMM"; 

    // Estado de la aspiradora
    static int posX = 0, posY = 0;
    static int pasos = 0;
    static int suciedadRestante = 0; 

    // Nuevas variables 
    static int bateria;             
    static int bolsaActual = 0;    
    static int capacidadBolsa = 10;

    public static void main(String[] args) {
        inicializarSuperficie();
        bateria = (filas * columnas) * 5; 

        System.out.println("--- INICIO SIMULACIÓN CON MEJORAS (PARTE 1) ---");
        imprimirEstado();

        while (suciedadRestante > 0 && bateria > 0) {
            
            // 1. Verificar Bolsa
            verificarBolsa();

            // 2. Limpiar
            limpiarZonaActual();

            // 3. Mover
            moverAspiradora();

            // 4. Mostrar 
            imprimirEstado();

            // Pausa 
            try { Thread.sleep(200); } catch (InterruptedException e) {}
        }

        // Resultado final
        System.out.println("--- FIN DEL PROCESO ---");
        if (bateria <= 0) System.out.println("MOTIVO: Batería agotada.");
        else if (suciedadRestante == 0) System.out.println("MOTIVO: Limpieza completada.");
        System.out.println("Pasos totales: " + pasos);
    }

    static void inicializarSuperficie() {
        posX = 0; posY = 0;
        suciedadRestante = 0;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if ((i == 2 && j == 2) || (i == 2 && j == 3) || (i == 5 && j > 3)) {
                    superficie[i][j] = MUEBLE;
                } else {
                    superficie[i][j] = SUCIO;
                    suciedadRestante++;
                }
            }
        }
        // IMPORTTANTEEEE Asegurar que donde inicia la aspiradora no es un mueble ni cuenta como sucio inicial
        if (superficie[posX][posY].equals(MUEBLE)) {
             posX++; 
        }
    }

    static void verificarBolsa() {
        if (bolsaActual >= capacidadBolsa) {
            System.out.println(">> ALERTA: Bolsa llena (" + bolsaActual + "). Vaciando...");
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            bolsaActual = 0;
            System.out.println(">> Bolsa vaciada. Reanudando...");
        }
    }

    static void limpiarZonaActual() {
        if (superficie[posX][posY].equals(SUCIO)) {
            superficie[posX][posY] = LIMPIO;
            suciedadRestante--;
            bolsaActual++; 
        }
    }

    static void moverAspiradora() {
        // NO BATTERY NO MOVE!!!
        if (bateria <= 0) return;

        Random aleatorio = new Random();
        int direccion = aleatorio.nextInt(4); 
        
        int nuevaX = posX;
        int nuevaY = posY;

        if (direccion == 0) nuevaX--;      // Arriba
        else if (direccion == 1) nuevaX++; // Abajo
        else if (direccion == 2) nuevaY--; // Izquierda
        else if (direccion == 3) nuevaY++; // Derecha

        // VALIDA
        if (nuevaX >= 0 && nuevaX < filas && 
            nuevaY >= 0 && nuevaY < columnas && 
            !superficie[nuevaX][nuevaY].equals(MUEBLE)) {
            
            posX = nuevaX;
            posY = nuevaY;
            pasos++;
        }
        
        //Restar batería
        bateria--; 
    }

    static void imprimirEstado() {
        System.out.println("\nBatería: " + bateria + " | Bolsa: " + bolsaActual + "/" + capacidadBolsa + " | Suciedad Restante: " + suciedadRestante);
        System.out.println("+---------------------------+");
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
