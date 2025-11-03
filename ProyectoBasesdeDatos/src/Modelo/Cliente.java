package Modelo;

public class Cliente {
    //Atributos
    private int idCliente;
    private String Nombrecliente;
    private String Apellidocliente;
    private int Cedula;
    private String telefono;
    private String mail;

    public Cliente() {
        this.idCliente = 0;
        this.Nombrecliente = "";
        this.Cedula = 0;
        this.Apellidocliente = "";
        this.telefono = "";
        this.mail = "";
    }

    public Cliente(int idCliente, String Nombrecliente, String Apellidocliente,int Cedula, String telefono, String mail) {
        this.idCliente = idCliente;
        this.Nombrecliente = Nombrecliente;
        this.Apellidocliente = Apellidocliente;
        this.Cedula = Cedula;
        this.telefono = telefono;
        this.mail = mail;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombrecliente() {
        return Nombrecliente;
    }

    public void setNombrecliente(String Nombrecliente) {
        this.Nombrecliente = Nombrecliente;
    }

    public String getApellidocliente() {
        return Apellidocliente;
    }

    public void setApellidocliente(String Apellidocliente) {
        this.Apellidocliente = Apellidocliente;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public int getCedula() {
        return Cedula;
    }

    public void setCedula(int Cedula) {
        this.Cedula = Cedula;
    }
    
    
    
    
}
