package model;

public class PedidoComida extends Pedido {

    public PedidoComida(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public void asignarRepartidor() {
        this.repartidor = "Repartidor de comida";
    }

    @Override
    public int calcularTiempoEntrega() {
        return 15 + (int)(2 * distanciaKm);
    }
}