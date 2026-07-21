/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author yarie
 */
public class Pedido {
    // Parametros
    private String codigo;
    private String cliente;
    private String platillo;
    private int cantidad;
    private String estado;
    private double total;

    //Constructores
    public Pedido() {
    }

    public Pedido(String codigo, String cliente, String platillo, int cantidad, String estado, double total) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.platillo = platillo;
        this.cantidad = cantidad;
        this.estado = estado;
        this.total = total;
    }

    //Getters y setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getPlatillo() {
        return platillo;
    }

    public void setPlatillo(String platillo) {
        this.platillo = platillo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
    
    @Override
    public String toString() {
        return "Pedido(" + "codigo='" + codigo + '\'' +
            ", cliente='" + cliente + '\'' + ", platillo='" + platillo + '\'' +
            ", cantidad=" + cantidad + ", estado='" + estado + '\'' +
            ", total=" + total + ")";
    }
    
}
