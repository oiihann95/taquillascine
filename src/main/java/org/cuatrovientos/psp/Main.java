
package org.cuatrovientos.psp;

public class Main {

    public static void main(String[] args) {

        // Configuración de la simulación
        int numAsientos = 200;
        int numColas = 4;
        int maxCompradoresCola = 10;
        int numTaquillas = 2;

        int tiempoMinimoLlegada = 4;
        int tiempoMaximoLlegada = 8;

        Cine cine = new Cine(numAsientos);

        GestorColas gestorColas = new GestorColas(numColas, maxCompradoresCola);

        // Crear el generador de compradores
        GeneradorCompradores generador = new GeneradorCompradores(
                gestorColas, tiempoMinimoLlegada, tiempoMaximoLlegada);

        // Crear las taquillas
        Taquilla[] taquillas = new Taquilla[numTaquillas];

        for (int i = 0; i < numTaquillas; i++) {
            taquillas[i] = new Taquilla(i + 1, gestorColas, cine);
        }

        // Iniciar la simulación
        generador.start();

        for (int i = 0; i < numTaquillas; i++) {
            taquillas[i].start();
        }
    }
}
