package org.cuatrovientos.psp;

import java.util.Random;

public class Taquilla extends Thread {

    private int id;
    private GestorColas gestorColas;
    private Cine cine;

    public Taquilla(int id, GestorColas gestorColas, Cine cine) {
        this.id = id;
        this.gestorColas = gestorColas;
        this.cine = cine;
    }

    @Override
    public void run() {

        while (true) {
            try {
                Comprador comprador = this.gestorColas.obtenerComprador();

                if (comprador == null) {
                    break;
                }

                System.out.println("Taquilla " + id + " está atendiendo al comprador " + comprador.getId());

                atenderComprador();

                boolean entradaVendida = cine.venderEntrada();

                if (entradaVendida) {
                    System.out.println("Comprador " + comprador.getId() + " ha conseguido entrada");
                } else {
                    System.out.println("Comprador " + comprador.getId() + " se ha quedado sin entrada");
                }

            } catch (InterruptedException e) {
                System.out.println("Taquilla interrumpida");
                break;
            }
        }

        System.out.println("Taquilla " + id + " ha cerrado.");
    }

    public void atenderComprador() throws InterruptedException {
        Random random = new Random();

        int tiempoVenta = random.nextInt(Configuracion.TIEMPO_MINIMO_VENTA, Configuracion.TIEMPO_MAXIMO_VENTA + 1);

        Thread.sleep((tiempoVenta * 1000) / Configuracion.FACTOR_SIMULACION);
    }
}
