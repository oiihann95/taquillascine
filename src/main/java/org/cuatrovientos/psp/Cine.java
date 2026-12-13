package org.cuatrovientos.psp;

import java.util.concurrent.Semaphore;

public class Cine {

    private Semaphore semaforoEntradas;
    private int entradasDisponibles;

    public Cine(int numAsientos) {
        this.semaforoEntradas = new Semaphore(1);
        this.entradasDisponibles = numAsientos;
    }

    public boolean venderEntrada() throws InterruptedException {
        semaforoEntradas.acquire();

        try {
            if (entradasDisponibles > 0) {
                entradasDisponibles--;
                return true;
            }

            return false;
        } finally {
            semaforoEntradas.release();
        }
    }
}
