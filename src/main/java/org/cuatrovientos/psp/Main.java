
package org.cuatrovientos.psp;

public class Main {

    public static void main(String[] args) {

        long horaInicio = System.currentTimeMillis();

        Cine cine = new Cine(Configuracion.NUM_ASIENTOS);

        GestorColas gestorColas = new GestorColas(
                Configuracion.NUM_COLAS,
                Configuracion.MAX_COMPRADORES_COLA);

        GeneradorCompradores generador = new GeneradorCompradores(
                gestorColas,
                Configuracion.TIEMPO_MINIMO_LLEGADA,
                Configuracion.TIEMPO_MAXIMO_LLEGADA);

        Taquilla[] taquillas = new Taquilla[Configuracion.NUM_TAQUILLAS];

        for (int i = 0; i < taquillas.length; i++) {
            taquillas[i] = new Taquilla(i + 1, gestorColas, cine);
        }

        generador.start();

        for (int i = 0; i < taquillas.length; i++) {
            taquillas[i].start();
        }

        try {

            generador.join();

            for (int i = 0; i < taquillas.length; i++) {
                taquillas[i].join();
            }

        } catch (InterruptedException e) {
            System.out.println("La simulación ha sido interrumpida.");
            return;
        }

        long horaFin = System.currentTimeMillis();
        long tiempoTotal = horaFin - horaInicio;

        System.out.println("RESULTADOS");

        System.out.println("Entradas vendidas: " + cine.getEntradasVendidas());

        System.out.println("Compradores atendidos sin entrada: " + cine.getCompradoresSinEntrada());
        System.out.println("Compradores rechazados por las colas: " + gestorColas.getCompradoresRechazados());
        System.out.println("Total compradores sin entrada: "
                + (cine.getCompradoresSinEntrada() + gestorColas.getCompradoresRechazados()));

        System.out.println("Tiempo total de venta: " + tiempoTotal / 1000 + " segundos");

    }
}
