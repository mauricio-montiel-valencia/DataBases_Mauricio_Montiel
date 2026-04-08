package model;

import java.util.ArrayList;
import java.util.List;

public class Factura {
    private int idFactura;
    private int idCliente;
    private List<DetalleFactura> detalles = new ArrayList<>();

    public Factura() {
    }

    public Factura(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public List<DetalleFactura> getDetalles() {
        return detalles;
    }

    public void agregarDetalle(DetalleFactura detalle) {
        this.detalles.add(detalle);
    }

    public double calcularTotal() {
        return detalles.stream().mapToDouble(DetalleFactura::getSubtotal).sum();
    }
}