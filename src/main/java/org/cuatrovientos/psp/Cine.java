package org.cuatrovientos.psp;

import java.util.concurrent.Semaphore;

public class Cine {

    private Semaphore semaforoEntradas;
    private int entradasDisponibles;

    private int entradasVendidas = 0;
    private int compradoresSinEntrada = 0;

    public Cine(int numAsientos) {
        this.semaforoEntradas = new Semaphore(1);
        this.entradasDisponibles = numAsientos;
    }

    public boolean venderEntrada() throws InterruptedException {
        semaforoEntradas.acquire();

        try {
            if (entradasDisponibles > 0) {
                entradasDisponibles--;
                entradasVendidas++;
                return true;
            } else {
                compradoresSinEntrada++;
                return false;
            }
        } finally {
            semaforoEntradas.release();
        }
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }

    public int getCompradoresSinEntrada() {
        return compradoresSinEntrada;
    }
}
