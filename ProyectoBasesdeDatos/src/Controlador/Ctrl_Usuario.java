package Controlador;

import Conexion.Conexion;
import java.sql.Connection;
import Modelo.Usuario;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class Ctrl_Usuario {
    
    public boolean loginUser(Usuario objeto){
        
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        String sql = "SELECT usuario,password from Usuario where usuario = '"+objeto.getUsuario()+"' and password = '"+objeto.getPassword()+"'";
        Statement st;
        try{
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                respuesta = true;
            }
            
            
        }catch(SQLException e){
            System.out.println("Error al Iniciar Sesion");
            JOptionPane.showMessageDialog(null,"Error al iniciar sesion");
        }
        
        return respuesta;
    }
    
    public boolean guardar(Usuario objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Usuario VALUES (?,?,?)");
            consulta.setInt(1, 0);
            consulta.setString(2, objeto.getUsuario());
            consulta.setString(3, objeto.getPassword());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar Usuario" + e);
        }

        return respuesta;
    }
    
    public boolean ExisteUsuario(String usuario){
        boolean respuesta = false;
        String sql = "SELECT usuario from Usuario where usuario = '"+usuario+"';";
        Statement st;
        
        try{
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                respuesta = true;
            }
            
        }catch(SQLException e){
            System.out.println("Error al consultar usuario" + e);
        }
        
        return respuesta;
    }
    
    public boolean actualizar(Usuario objeto, int idUsuario) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Usuario SET usuario = ?, password = ? WHERE idUsuario = '" + idUsuario + "'");
            consulta.setString(1, objeto.getUsuario());
            consulta.setString(2, objeto.getPassword());
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente:" + e);
        }

        return respuesta;
    }

    // Metodo para eliminar suela
    public boolean eliminar(int idUsuario) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("DELETE FROM Usuario WHERE idUsuario = '" + idUsuario + "'");
            consulta.executeUpdate();

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario:" + e);
        }

        return respuesta;
    }
    
}
