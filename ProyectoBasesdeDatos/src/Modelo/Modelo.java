package Modelo;

public class Modelo {

    private int idModelo;
    private String NombreModelo;

    public Modelo() {
        this.idModelo = 0;
        this.NombreModelo = "";
    }

    public Modelo(int idModelo, String NombreModelo) {
        this.idModelo = idModelo;
        this.NombreModelo = NombreModelo;
    }

    public int getIdModelo() {
        return idModelo;
    }

    public void setIdModelo(int idModelo) {
        this.idModelo = idModelo;
    }

    public String getNombreModelo() {
        return NombreModelo;
    }

    public void setNombreModelo(String NombreModelo) {
        this.NombreModelo = NombreModelo;
    }
}
