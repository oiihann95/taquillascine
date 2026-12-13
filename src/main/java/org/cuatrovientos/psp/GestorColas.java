package org.cuatrovientos.psp;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class GestorColas {
    private ArrayList<ArrayList<Comprador>> colas;

    private Semaphore semaforoCompradores;
    private Semaphore semaforoColas;

    public GestorColas(int numColas) {
        this.colas = crearColas(numColas);

        this.semaforoCompradores = new Semaphore(0);
        this.semaforoColas = new Semaphore(1);
    }

}

public ArrayList<ArrayList<Comprador>> crearColas(int numColas) {

    ArrayList<ArrayList<Comprador>> colas = new ArrayList<>();

    for (int i = 0; i < numColas; i++) {
        colas.add(new ArrayList<Comprador>());
    }

    return colas;
}
