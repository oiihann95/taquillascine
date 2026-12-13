
package org.cuatrovientos.psp;

import java.util.Random;

public class GeneradorCompradores extends Thread {

    private GestorColas gestorColas;
    private int tiempoMinimo;
    private int tiempoMaximo;
    private int idComprador = 1;

    public GeneradorCompradores(GestorColas gestorColas, int tiempoMinimo, int tiempoMaximo) {
        this.gestorColas = gestorColas;
        this.tiempoMinimo = tiempoMinimo;
        this.tiempoMaximo = tiempoMaximo;
    }

    @Override
    public void run() {
        Random random = new Random();
        long horaInicio = System.currentTimeMillis();
        while (System.currentTimeMillis() - horaInicio < (Configuracion.TIEMPO_SIMULACION * 60 * 1000)
                / Configuracion.FACTOR_SIMULACION) {
            Comprador comprador = new Comprador(idComprador);
            this.idComprador++;

            try {
                boolean anadido = gestorColas.anadirComprador(comprador);

                if (anadido) {
                    System.out.println("El comprador " + comprador.getId() + " ha entrado en la cola.");
                } else {
                    System.out.println("El comprador " + comprador.getId() + " no ha entrado en la cola.");
                }

                int tiempoEspera = random.nextInt(tiempoMaximo - tiempoMinimo + 1) + tiempoMinimo;

                Thread.sleep((tiempoEspera * 1000) / Configuracion.FACTOR_SIMULACION);

            } catch (InterruptedException e) {
                System.out.println("Generador de compradores interrumpido.");
                break;
            }
        }
        try {
            gestorColas.finalizarGenerador(Configuracion.NUM_TAQUILLAS);
        } catch (InterruptedException e) {
            System.out.println("Error al finalizar el generador.");
        }
    }
}
