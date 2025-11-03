package Modelo;

public class Vendedor {
    private int idTrabajador;
    private String NombreTrabajador;
    private String ApellidoTrabajador;
    private int Cedula;
    private String Telefono;
    private String fecha_contratacion;

    public Vendedor() {
        this.idTrabajador = 0;
        this.NombreTrabajador = "";
        this.ApellidoTrabajador = "";
        this.Cedula = 0;
        this.Telefono = "";
        this.fecha_contratacion = "";
    }

    public Vendedor(int idTrabajador, String NombreTrabajador, String ApellidoTrabajador, int Cedula, String Telefono, String fecha_contratacion) {
        this.idTrabajador = idTrabajador;
        this.NombreTrabajador = NombreTrabajador;
        this.ApellidoTrabajador = ApellidoTrabajador;
        this.Cedula = Cedula;
        this.Telefono = Telefono;
        this.fecha_contratacion = fecha_contratacion;
    }

    public int getIdTrabajador() {
        return idTrabajador;
    }

    public void setIdTrabajador(int idTrabajador) {
        this.idTrabajador = idTrabajador;
    }

    public String getNombreTrabajador() {
        return NombreTrabajador;
    }

    public void setNombreTrabajador(String NombreTrabajador) {
        this.NombreTrabajador = NombreTrabajador;
    }

    public String getApellidoTrabajador() {
        return ApellidoTrabajador;
    }

    public void setApellidoTrabajador(String ApellidoTrabajador) {
        this.ApellidoTrabajador = ApellidoTrabajador;
    }

    public int getCedula() {
        return Cedula;
    }

    public void setCedula(int Cedula) {
        this.Cedula = Cedula;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public String getFecha_contratacion() {
        return fecha_contratacion;
    }

    public void setFecha_contratacion(String fecha_contratacion) {
        this.fecha_contratacion = fecha_contratacion;
    }
    
    
    
    
}
