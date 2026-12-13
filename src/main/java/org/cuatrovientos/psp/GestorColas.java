package org.cuatrovientos.psp;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class GestorColas {
    private ArrayList<ArrayList<Comprador>> colas;
    private int maxCompradoresCola;
    private Semaphore semaforoCompradores;
    private Semaphore semaforoColas;
    private boolean generadorTerminado = false;
    private int compradoresRechazados = 0;

    public GestorColas(int numColas, int maxCompradoresCola) {
        this.colas = crearColas(numColas);
        this.maxCompradoresCola = maxCompradoresCola;
        this.semaforoCompradores = new Semaphore(0);
        this.semaforoColas = new Semaphore(1);
    }

    public ArrayList<ArrayList<Comprador>> crearColas(int numColas) {

        ArrayList<ArrayList<Comprador>> colas = new ArrayList<>();

        for (int i = 0; i < numColas; i++) {
            colas.add(new ArrayList<Comprador>());
        }

        return colas;
    }

    public boolean anadirComprador(Comprador comprador) throws InterruptedException {
        semaforoColas.acquire();
        try {

            for (ArrayList<Comprador> cola : colas) {
                if (cola.size() < this.maxCompradoresCola) {
                    cola.add(comprador);
                    semaforoCompradores.release();
                    return true;
                }
            }
            compradoresRechazados++;
            return false;
        } finally {
            semaforoColas.release();
        }
    }

    public Comprador obtenerComprador() throws InterruptedException {

        semaforoCompradores.acquire();
        semaforoColas.acquire();

        try {
            for (ArrayList<Comprador> cola : colas) {
                if (cola.size() > 0) {
                    Comprador comprador = cola.get(0);
                    cola.remove(0);
                    return comprador;
                }
            }

            if (generadorTerminado) {
                return null;
            }

            return null;

        } finally {
            semaforoColas.release();
        }
    }

    public void finalizarGenerador(int numTaquillas) throws InterruptedException {

        semaforoColas.acquire();

        try {
            this.generadorTerminado = true;
        } finally {
            semaforoColas.release();
        }

        for (int i = 0; i < numTaquillas; i++) {
            semaforoCompradores.release();
        }
    }

    public int getCompradoresRechazados() {
        return compradoresRechazados;
    }
}
