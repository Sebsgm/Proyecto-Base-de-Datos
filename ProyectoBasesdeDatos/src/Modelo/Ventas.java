package Modelo;

public class Ventas {
    
    private int idVentas;
    private int idCliente;
    private int idSuela;
    private int idTrabajador;
    private String Fecha_venta;
    private int cantidadvendida;
    private int totalventa;

    public Ventas() {
        this.idVentas = 0;
        this.idCliente = 0;
        this.idSuela = 0;
        this.idTrabajador = 0;
        this.Fecha_venta = "";
        this.cantidadvendida =  0;
        this.totalventa = 0;
    }

    public Ventas(int idVentas, int idCliente, int idSuela, int idTrabajador, String Fecha_venta, int cantidadvendida, int totalventa) {
        this.idVentas = idVentas;
        this.idCliente = idCliente;
        this.idSuela = idSuela;
        this.idTrabajador = idTrabajador;
        this.Fecha_venta = Fecha_venta;
        this.cantidadvendida = cantidadvendida;
        this.totalventa = totalventa;
    }

    public int getIdVentas() {
        return idVentas;
    }

    public void setIdVentas(int idVentas) {
        this.idVentas = idVentas;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdSuela() {
        return idSuela;
    }

    public void setIdSuela(int idSuela) {
        this.idSuela = idSuela;
    }

    public int getIdTrabajador() {
        return idTrabajador;
    }

    public void setIdTrabajador(int idTrabajador) {
        this.idTrabajador = idTrabajador;
    }

    public String getFecha_venta() {
        return Fecha_venta;
    }

    public void setFecha_venta(String Fecha_venta) {
        this.Fecha_venta = Fecha_venta;
    }

    public int getCantidadvendida() {
        return cantidadvendida;
    }

    public void setCantidadvendida(int cantidadvendida) {
        this.cantidadvendida = cantidadvendida;
    }

    public int getTotalventa() {
        return totalventa;
    }

    public void setTotalventa(int totalventa) {
        this.totalventa = totalventa;
    }
 
    
}
