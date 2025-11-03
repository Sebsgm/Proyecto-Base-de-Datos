package Controlador;

import Conexion.Conexion;
import Modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ctrl_Cliente {
    public boolean guardar(Cliente objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Cliente VALUES (?,?,?,?,?,?)");
            consulta.setInt(1, 0);
            consulta.setString(2, objeto.getNombrecliente());
            consulta.setString(3, objeto.getApellidocliente());
            consulta.setInt(4, objeto.getCedula());
            consulta.setString(5, objeto.getTelefono());
            consulta.setString(6, objeto.getMail());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar cliente" + e);
        }

        return respuesta;
    }
    
    public boolean ExisteCliente(String Cedula){
        boolean respuesta = false;
        String sql = "SELECT Cedula from Cliente where Cedula = '"+Cedula+"';";
        Statement st;
        
        try{
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                respuesta = true;
            }
            
        }catch(SQLException e){
            System.out.println("Error al consultar cliente" + e);
        }
        
        return respuesta;
    }
    
    // Metodo actualizar
    public boolean actualizar(Cliente objeto, int idCliente) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Cliente SET NombreCliente = ?, ApellidoCliente = ?, Cedula = ?, Telefono = ?, Mail = ? WHERE idCliente = '" + idCliente + "'");
            consulta.setString(1, objeto.getNombrecliente());
            consulta.setString(2, objeto.getApellidocliente());
            consulta.setInt(3, objeto.getCedula());
            consulta.setString(4, objeto.getTelefono());
            consulta.setString(5, objeto.getMail());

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
    public boolean eliminar(int idCliente) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("DELETE FROM Cliente WHERE idCliente = '" + idCliente + "'");
            consulta.executeUpdate();

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente:" + e);
        }

        return respuesta;
    }
}
