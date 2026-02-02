package model;

import java.util.List;
import java.util.Random;

public class Repartidor implements Runnable {

    private String nombre;
    private List<Pedido> pedidos;
    private Random random = new Random();

    public Repartidor(String nombre, List<Pedido> pedidos) {
        this.nombre = nombre;
        this.pedidos = pedidos;
    }

    @Override
    public void run() {

        for (Pedido pedido : pedidos) {
            try {
                System.out.println("[Repartidor: " + nombre + "] Entregando "
                        + pedido.getClass().getSimpleName()
                        + " #" + pedido.getIdPedido() + "...");

                pedido.actualizarEstado("En camino con " + nombre);

                int tiempoEntrega = 1000 + random.nextInt(2000);
                Thread.sleep(tiempoEntrega);

                pedido.actualizarEstado("Entregado por " + nombre);

                System.out.println("[Repartidor: " + nombre + "] Pedido #"
                        + pedido.getIdPedido() + " entregado.");

            } catch (InterruptedException e) {
                System.out.println("[Repartidor: " + nombre + "] Entrega interrumpida del pedido #"
                        + pedido.getIdPedido());
            }
        }
    }
}