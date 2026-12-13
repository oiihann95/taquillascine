package org.cuatrovientos.psp;

public class Comprador {

    private int id;
    private long horaLlegada;

    public Comprador(int id) {
        this.id = id;
        this.horaLlegada = System.currentTimeMillis();
    }

    public int getId() {
        return id;
    }

    public long getHoraLlegada() {
        return horaLlegada;
    }

}
