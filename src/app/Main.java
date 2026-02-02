package app;

import model.*;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) {

        Pedido p1 = new PedidoComida(1, "Providencia 1234", 3);
        Pedido p2 = new PedidoEncomienda(2, "Centro 2501", 8);
        Pedido p3 = new PedidoExpress(3, "La Florida 1350", 6);
        Pedido p4 = new PedidoComida(4, "Ñuñoa 555", 2);
        Pedido p5 = new PedidoExpress(5, "Maipú 890", 7);
        Pedido p6 = new PedidoEncomienda(6, "Las Condes 444", 10);

        List<Pedido> lista1 = Arrays.asList(p1, p2);
        List<Pedido> lista2 = Arrays.asList(p3, p4);
        List<Pedido> lista3 = Arrays.asList(p5, p6);

        Repartidor r1 = new Repartidor("Carlos", lista1);
        Repartidor r2 = new Repartidor("María", lista2);
        Repartidor r3 = new Repartidor("Pedro", lista3);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.execute(r1);
        executor.execute(r2);
        executor.execute(r3);

        executor.shutdown();
    }
}
