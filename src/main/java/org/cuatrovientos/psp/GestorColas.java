package org.cuatrovientos.psp;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class GestorColas {
    private ArrayList<ArrayList<Comprador>> colas;
    private int maxCompradoresCola;
    private Semaphore semaforoCompradores;
    private Semaphore semaforoColas;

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
            return false;
        } finally {
            semaforoColas.release();
        }
    }

    public Comprador obtenerComprador() throws InterruptedException {

        Comprador comprador;

        semaforoCompradores.acquire();
        semaforoColas.acquire();

        try {

            for (ArrayList<Comprador> cola : colas) {

                if (cola.size() > 0) {

                    comprador = cola.get(0);
                    cola.remove(0);

                    return comprador;
                }
            }

            return null;

        } finally {
            semaforoColas.release();
        }
    }
}
