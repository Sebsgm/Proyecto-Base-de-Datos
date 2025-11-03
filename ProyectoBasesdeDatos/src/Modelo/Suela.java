package Modelo;

public class Suela {
    private int idSuela;
    private String Nombresuela;
    private int cantidad;
    private String color;
    private int precio;
    private int talla;
    private int idModelo;

    public Suela() {
        this.idSuela = 0;
        this.Nombresuela = "";
        this.cantidad = 0;
        this.color = "";
        this.precio = 0;
        this.talla = 0;
        this.idModelo = 0;
    }

    public Suela(int idSuela, String Nombresuela,int cantidad, String color, int precio, int talla, int idModelo) {
        this.idSuela = idSuela;
        this.Nombresuela = Nombresuela;
        this.cantidad = cantidad;
        this.color = color;
        this.precio = precio;
        this.talla = talla;
        this.idModelo = idModelo;
    }

    public int getIdSuela() {
        return idSuela;
    }

    public void setIdSuela(int idSuela) {
        this.idSuela = idSuela;
    }

    public String getNombresuela() {
        return Nombresuela;
    }

    public void setNombresuela(String Nombresuela) {
        this.Nombresuela = Nombresuela;
    }
    
    

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getTalla() {
        return talla;
    }

    public void setTalla(int talla) {
        this.talla = talla;
    }

    public int getIdModelo() {
        return idModelo;
    }

    public void setIdModelo(int idModelo) {
        this.idModelo = idModelo;
    }
    
    
    
    
    
}
