package Modelo;

public class Usuario {
    
    private int idUsuario;
    private String Usuario;
    private String password;

    public Usuario() {
        this.idUsuario = 0;
        this.Usuario = "";
        this.password = "";
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getUsuario() {
        return Usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setUsuario(String Usuario) {
        this.Usuario = Usuario;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    
    
}
