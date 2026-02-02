package model;

import java.util.ArrayList;
import java.util.List;

public abstract class Pedido implements Despachable, Cancelable, Rastreable {

    protected int idPedido;
    protected String direccionEntrega;
    protected double distanciaKm;
    protected String repartidor;
    protected List<String> historialEstados = new ArrayList<>();

    public Pedido(int idPedido, String direccionEntrega, double distanciaKm) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;
        actualizarEstado("Pedido creado");
    }

    public abstract void asignarRepartidor();
    public abstract int calcularTiempoEntrega();

    public void mostrarResumen() {
        System.out.println("ID Pedido: " + idPedido);
        System.out.println("Dirección: " + direccionEntrega);
        System.out.println("Distancia: " + distanciaKm + " km");
        System.out.println("Repartidor: " + repartidor);
    }

    @Override
    public void despachar() {
        actualizarEstado("Pedido despachado");
        System.out.println("Pedido " + idPedido + " fue despachado.");
    }

    @Override
    public void cancelar() {
        actualizarEstado("Pedido cancelado");
        System.out.println("Pedido " + idPedido + " fue cancelado.");
    }

    @Override
    public void actualizarEstado(String estado) {
        historialEstados.add(estado);
    }

    @Override
    public void verHistorial() {
        System.out.println("Historial del pedido " + idPedido + ":");
        for (String estado : historialEstados) {
            System.out.println("- " + estado);
        }
    }

    public int getIdPedido() {
        return idPedido;
    }
}
